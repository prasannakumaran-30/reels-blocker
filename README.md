# Reels Blocker

An Android app that keeps Instagram useful and takes the Reels out of it. Stories, posts and DMs work as normal. The Reels tab, reels from Search, and suggested reels in the feed get bounced back the moment they open. Reels from people you follow still play.

![Reels Blocker intro](media/reels-blocker-intro.gif)

▶️ [Watch it with sound (MP4)](media/reels-blocker-intro.mp4)

<!-- Add screenshots here, e.g.
<p>
  <img src="screenshots/home-on.png" width="250">
  <img src="screenshots/home-off.png" width="250">
</p>
-->

## What it blocks

| Where | Result |
|---|---|
| Reels tab (bottom bar) | Blocked |
| Reels opened from Search / Explore | Blocked |
| "Suggested for you" reels opened from the Home feed | Blocked |
| Reels from accounts you follow | Allowed |
| Stories, posts, DMs | Allowed |

## Features

- On/off toggle in the app, styled like an Instagram profile page
- Quick Settings tile, so you can switch it from the notification shade
- Counter for reels skipped today, this week and all time

## How it works

The app runs an Android accessibility service that listens to Instagram only.

The first version tried to read Instagram's screen layout to spot the Reels player. On my test phone (Samsung, Android 16) the system refused to give the service screen access at all, even with the right config. So the app takes a different route: it listens to the events Instagram sends when you tap or when something appears, and reads their labels.

- Tapping the Reels tab sends a click event labelled "Reels", so the app presses Back.
- A full-screen reel announces its side buttons ("Reshare number is...", "Reposted..."), which only exist in the reel player. If you came from Search, it goes back.
- Feed posts from accounts you don't follow are labelled "Suggested for you". If one of those was on screen in the last few seconds and a reel opens, it goes back.

No screen reading, no network access, nothing leaves the phone.

## Setup

1. Clone the repo and open it in Android Studio.
2. Connect an Android phone (8.0 or newer) with USB debugging on, and click Run.
3. Open the app, tap **Permissions**, and turn on **Reels Blocker** under accessibility services.
4. Optional: add the Reels Blocker tile from the Quick Settings edit screen.

## Limitations

- You can still scroll through "Suggested for you" posts in the Home feed and watch suggested reels there, since they autoplay inline like normal posts. The app can only press Back, not hide or skip posts inside the feed, so only reels opened full-screen are blocked. Tip: tap the Instagram logo and choose **Following** for a feed without suggestions.
- Detection relies on Instagram's labels, so it may need updates when Instagram changes its app or if your phone language isn't English.
- The suggested-reel check is timing based, so a followed reel right below a suggested post can occasionally get blocked.

## Built with

Kotlin, Android AccessibilityService, TileService, SharedPreferences, Material Components.

---

Intro video music: Sascha Ende, ende.app (CC BY 4.0).

Not affiliated with or endorsed by Instagram or Meta.
