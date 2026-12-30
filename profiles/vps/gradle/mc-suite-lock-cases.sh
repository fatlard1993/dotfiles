#!/bin/bash
# mc-suite-lock-cases.sh [case]: every promise of the second line, on a pretend server and pretend builds; all cases at once
me=$(readlink -f "$0"); L=${MC_LOCK:-$(dirname "$me")/../../../bin/mc-suite-lock}
cases="beside same awake wakes unnamed named wrong keeps four shared stopped whole"
if [ $# = 0 ]; then
	out=$(mktemp -d); cp "$me" $out/run; export MC_LOCK=$L; for c in $cases; do (cd /; timeout -k 2 50 bash "$out/run" $c > $out/$c 2>&1; r=$?; [ $r = 0 ] || echo "BAD  $c exit $r" >> $out/$c) & done; wait
	for c in $cases; do cat $out/$c; done; n=$(cat $out/[a-z]* | grep -c "^ok"); if grep -q "^BAD" $out/*; then echo "NOT RIGHT ($n ok)"; else echo "ALL OK ($n)"; fi; rm -rf "$out"; exit
fi
T=$(mktemp -d); export XDG_RUNTIME_DIR=$T/run MC_SUITE_SERVER="pretend-house-$$-" MC_SECOND_FREE_MB=100 MC_SECOND_MEMORY_MB=100 MC_MIN_FREE_MB=100; mkdir -p $T/run; : > $T/log; cp "$L" $T/mc-suite-lock; L=$T/mc-suite-lock; cd $T
unset MC_SUITE_LOCKED MC_SUITE_USES MC_SUITE_ONLY MC_SUITE_LINE; trap 'rm -rf "$T"' EXIT
for d in a b; do mkdir -p $T/$d/pandorical $T/$d/mod; cat > $T/$d/mod/gradlew <<G
#!/bin/bash
"$L" --folder ../pandorical || exit 9
echo "start \$2 line=\${MC_SUITE_LINE:-1}" >> $T/log
sleep \$3
echo "end \$2" >> $T/log
exit \${4:-0}
G
chmod +x $T/$d/mod/gradlew; done
bad=0; ok() { if eval "$2"; then echo "ok   $1"; else echo "BAD  $1"; bad=1; sed 's/^/       /' $T/log; fi; }
go() { cd $T/$1/mod; shift; exec "$L" ./gradlew runClientGameTest "$@" 2>> $T/err; }
job() { exec "$L" bash -c "$1" 2>> $T/err; }
all() { tr "\n" " " < $T/log; }
up() { exec -a "$MC_SUITE_SERVER" sleep $1; }
export T L
case $1 in
beside) (go a one 5) & sleep 1; (go b two 1 7); r=$?; ok "different folders run side by side" '[ "$(all)" = "start one line=1 start two line=2 end two " ]'; ok "its exit code comes back" "[ $r = 7 ]" ;;
same) (go a one 3) & sleep 1; (go a two 0); ok "the same folder never runs twice at once" '[ "$(all | sed "s/line=. //g")" = "start one end one start two end two " ]' ;;
awake) (up 9) & sleep .3; (go a one 4) & sleep 1; (go b two 0); ok "one at a time while the server is up" '[ "$(all)" = "start one line=1 end one start two line=1 end two " ]' ;;
wakes) (go a one 12) & sleep 1; (go b two 6.$$; echo) & b=$!; sleep 2; ok "the second is running" 'grep -q "two line=2" $T/log'; (up 25) & sleep 4; ok "stops within seconds of the server waking" '! pgrep -f "^sleep 6[.]$$\$" > /dev/null'; wait $b; ok "and starts over in the first line" '[ "$(all)" = "start one line=1 start two line=2 end one start two line=1 end two " ]' ;;
unnamed) (go a one 4) & sleep 1; (job 'echo "script ${MC_SUITE_LINE:-1}" >> $T/log'); ok "a script that names no folder keeps to the first line" '[ "$(all)" = "start one line=1 end one script 1 " ]' ;;
named) (go a one 6) & sleep 1; (MC_SUITE_USES=$T/b/pandorical job 'echo "script ${MC_SUITE_LINE:-1}" >> $T/log'); ok "a script that names one may go second" '[ "$(all)" = "start one line=1 script 2 " ]' ;;
wrong) (go a one 5) & sleep 1; (MC_SUITE_USES=$T/b/pandorical job 'cd $T/a/mod && ./gradlew x wrong 0'); r=$?; ok "a folder it never named is refused" "[ $r = 9 ] && ! grep -q wrong $T/log" ;;
keeps) (job 'cd $T/b/mod; ./gradlew x first 0; sleep 6; echo "end job" >> $T/log') & sleep 2; (MC_SUITE_ONLY=2 MC_SUITE_USES=$T/b/pandorical job 'echo second >> $T/log'); ok "a folder stays with its job until the job ends" '[ "$(all)" = "start first line=1 end first end job second " ]' ;;
four) (job 'cd $T/a/mod; for i in 1 2 3 4; do ./gradlew x p$i 2 & done; wait'); ok "one job may build a folder four times at once" '[ $(grep -c end $T/log) = 4 ] && [ "$(sed -n 4p $T/log | cut -c1-5)" = start ]' ;;
shared) export MINECRAFT_SUITE=$T/b; (go a one 4) & sleep 1; (go b two 0); ok "the shared suite folder keeps to the first line" '[ "$(all)" = "start one line=1 end one start two line=1 end two " ]' ;;
stopped) (go a one 12) & sleep 1; (go b two 31.$$) & p=$!; sleep 2; ok "it is running" 'pgrep -f "^sleep 31[.]$$\$" > /dev/null'; kill $p; sleep 3; ok "stopping the job stops its build" '! pgrep -f "^sleep 31[.]$$\$" > /dev/null'; (go b three 0); ok "and frees the second line" 'grep -q "three line=2" $T/log' ;;
whole) (go a one 9) & sleep 1; (go a two 0) & sleep 1; (MC_SUITE_ONLY=2 MC_SUITE_USES=$T/b/pandorical job 'echo whole >> $T/log') & sleep 5; ok "a whole suite gives way to anyone waiting" '! grep -q whole $T/log'; sleep 14; ok "and runs after" 'grep -q whole $T/log' ;;
esac
exit $bad
