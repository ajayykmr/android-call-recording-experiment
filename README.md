# Android call recording experiment

An experiment in recording phone calls on Android, written in Kotlin. It isn't a finished app.

What it does:

- A `BroadcastReceiver` listens for phone state changes and shows a notification when a call is ringing, answered or ended.
- When a call is answered, it starts a foreground service that records with `MediaRecorder`, using the `VOICE_COMMUNICATION` source. When the call ends, it stops the service.
- The recording is saved to app-specific storage, and the main screen has play and stop buttons for it.

Where it stops:

- Android [lets an app capture audio during a call](https://developer.android.com/media/platform/sharing-audio-input) only if it is an accessibility service, or a pre-installed app with the `CAPTURE_AUDIO_OUTPUT` permission. This app is neither, so it can't record the call itself.
- The runtime permission request is commented out, so microphone and phone permissions have to be granted in system settings.
- Each recording overwrites the last one (`test.mp4`).
