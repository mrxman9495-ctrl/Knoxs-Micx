# Knox's mic'x

A redesigned Android meme soundboard based on the open-source [XTelegram/MemeMic](https://github.com/XTelegram/MemeMic) project.

## Target
- Samsung Galaxy A07 (SM-A075F), Android 17 / One UI 8.5
- Shizuku-powered AudioPolicy mic routing (no root, where supported)
- Free Fire / Free Fire MAX target selection
- Black + neon-blue interface and floating soundboard
- Mix real microphone + meme audio; stop restores normal mic routing

## Important
This repository is currently a starter scaffold. The original MemeMic engine and full app modules have **not yet been ported**, and no APK has been built or tested. Ordinary Android apps cannot inject a virtual mic into other apps without privileged audio routing; this project depends on the Shizuku shell service and device support.

## Upstream and licensing
Review and comply with the upstream project's license before adapting source:
https://github.com/XTelegram/MemeMic

## Planned modules
- Redesigned main dashboard and target app picker
- Shizuku shell service + AudioPolicy mixer adapted from upstream
- Floating board with play/stop/loop controls
- Local audio import and sound library
- GitHub Actions debug APK artifact

**Build status: scaffold only — not build-ready yet.**