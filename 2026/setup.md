# Setting Up `.aoc-session`

`init.cljs` reads your Advent of Code session cookie from a local `.aoc-session` file to download and cache puzzle inputs.

## 1. Grab the Cookie in Chrome

1. Sign in at [adventofcode.com](https://adventofcode.com).
2. Press **F12** (or **Ctrl+Shift+I**) to open DevTools.
3. Open the **Application** tab (click `>>` if it is hidden).
4. In the left sidebar, go to **Storage > Cookies > `https://adventofcode.com`**.
5. Find the row named `session` and copy its **Value** (a long hex string; do not include `session=`).

## 2. Create `.aoc-session`

Create a plain text file named `.aoc-session` in the same directory as `init.cljs` and paste only the cookie value inside:

```text
53616c7465645f5f...
```

## 3. Check `.gitignore`

Make sure `.aoc-session` (and your cached `input/` folder) are listed in `.gitignore` before committing:

```gitignore
.aoc-session
input/
```

## References

- [Chrome DevTools: View cookies](https://developer.chrome.com/docs/devtools/application/cookies)
- [r/adventofcode Automation Guidelines](https://www.reddit.com/r/adventofcode/wiki/faqs/automation/)