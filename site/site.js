import { readdirSync, readFileSync } from 'node:fs';
import { join } from 'node:path';

const ROOT = join(import.meta.dir, '..');

/**
 * The docs in the order the README's Learn more names them, then any it does not name, A to Z.
 * @param {string} readme - The README's text
 * @param {string[]} docs - The docs' paths in the repository
 * @returns {string[]} The paths in order
 */
export const pageOrder = (readme, docs) => {
	const learnMore = readme.split(/^## Learn more$/m)[1]?.split(/^## /m)[0] ?? readme;
	const named = [...learnMore.matchAll(/\]\((docs\/[^)#\s]+\.md)/g)].map(([, path]) => path);

	return [...new Set([...named.filter(path => docs.includes(path)), ...[...docs].sort()])];
};

const docs = readdirSync(join(ROOT, 'docs'))
	.filter(name => name.endsWith('.md'))
	.map(name => `docs/${name}`);

/** This repository as a docs site: what the library's buildSite needs to know about it. */
export const site = {
	name: 'dotfiles',
	title: 'dotfiles: every machine in the house, from one repo',
	repository: 'https://github.com/fatlard1993/dotfiles',
	address: 'https://fatlard1993.github.io/dotfiles/',
	preview: 'docs/desktop.png',
	groups: [
		{
			title: 'Docs',
			pages: ['README.md', ...pageOrder(readFileSync(join(ROOT, 'README.md'), 'utf8'), docs)].map(source => ({
				source,
			})),
		},
	],
};
