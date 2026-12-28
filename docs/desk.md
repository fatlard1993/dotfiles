# The desk

This page covers the children's laptops: how the same desktop is made usable by someone who can't read yet, and how to add a tile.

![The desk: rows of big picture tiles, each a game or a site](desk.png)

(The full desk has some forty tiles. The picture shows the ones whose icons are kept in this repo.)

## What's different

- **The launcher is the desk.** Every way of opening the launcher shows picture tiles instead of a list of apps. One click opens one; clicking away closes it.
- **The bar is five buttons:** close everything on this desktop, wallpaper, stay awake, battery, power.
- **Power is four big tiles**, so a stray click on the button does nothing by itself.
- **Four desktops**, not nine.
- **Sites open as apps**, with no address bar or tabs to get lost in.
- **Background services nobody there uses are off**, so an old laptop has its memory for games.

![The power menu: Lock, Sleep, Restart and Off, as four big tiles](desk-power.png)

For a grown-up at the same keyboard, `super + alt + space` opens the full launcher.

## Adding a tile

A tile is one file, `applications/desk-<name>.desktop`, in the machine's profile:

```ini
[Desktop Entry]
Type=Application
Name=Line Rider
Icon=desk-linerider
Exec=google-chrome --app=https://www.linerider.com/
Terminal=false
Categories=Desk;
```

For its picture, either:

- add a line to `desk-icons/sites.txt`, `linerider https://www.linerider.com/`, and the next update fetches the site's own icon, or
- put `desk-linerider.png` in `desk-icons/`, for a site whose icon says nothing to a child

The desk shows it the next time it opens.

## Looking after it

These laptops take updates and never make them. Each pulls this repo early every morning and applies it, or when next opened, so a tile added here is on the desk the next day.
