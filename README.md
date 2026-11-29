<div align="center">
  <h1>Tunely Music</h1>
  <h3>A clean, ad-free music player for Android.</h3>
</div>

---

Tunely Music is a music-only Android app: YouTube Music catalogue, your own playlists, liked songs,
downloads, lyrics, song recognition and an on-device recommendation engine — no accounts, no ads,
no tracking.

## What is in Tunely

- Music home with a greeting, quick search and quick ways in (Identify a song, Playlists, Moods & genres)
- Quick picks, charts, new releases, moods and genres, "Similar to" mixes
- Full music player: queue, lyrics (synced), crossfade, equalizer, sleep timer, casting
- Library: history, playlists, liked music, downloads, local files
- Offline downloads and local media playback
- Song recognition (tap **Identify a song**)
- Bright Tunely theme by default, plus the full theme catalogue and custom themes

The video parts of the original app (video home, Shorts, Subscriptions, Explore and video Search)
are switched off in Tunely.

## Building

Every push of a `.zip` to the repo root runs **Extract ZIP and Build Tunely**
(`.github/workflows/build-zip.yml`): the zip is extracted into the root and committed, then a
debug APK is built. Download it from **Actions → the run → Artifacts → Tunely-apk**.

Local build:

```bash
./gradlew assembleFossDebug
```

## Credits and license

Tunely Music is built on **[Flow](https://github.com/Flow-Tube/Flow)** by A-EDev and its
contributors, and on NewPipe Extractor. Like Flow, Tunely is licensed under the
**GNU General Public License v3.0** — see [License](License). If you share the APK, the source code
must be available under the same license.
