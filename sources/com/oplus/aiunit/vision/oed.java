package com.oplus.aiunit.vision;

import android.media.AudioManager;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class oed implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8014a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oed(Object obj, int i) {
        this.f8014a = i;
        this.b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005e, code lost:
        if (android.provider.Settings.Secure.getString(r5, "enabled_accessibility_services").contains("com.google.android.marvin.talkback/com.google.android.marvin.talkback.TalkBackService") != false) goto L_0x006a;
     */
    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAudioFocusChange(int r5) {
        /*
            r4 = this;
            int r0 = r4.f8014a
            r1 = 1
            java.lang.Object r4 = r4.b
            switch(r0) {
                case 0: goto L_0x000a;
                default: goto L_0x0008;
            }
        L_0x0008:
            goto L_0x0070
        L_0x000a:
            com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment r4 = (com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment) r4
            java.lang.String[] r0 = com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment.S
            r4.getClass()
            r0 = 0
            r2 = -3
            java.lang.String r3 = "MusicTrimFragment"
            if (r5 == r2) goto L_0x0037
            r2 = -2
            if (r5 == r2) goto L_0x002e
            r2 = -1
            if (r5 == r2) goto L_0x002e
            if (r5 == r1) goto L_0x0028
            r4 = 2
            if (r5 == r4) goto L_0x006f
            java.lang.String r4 = "Unknown audio focus change code"
            com.oplus.aiunit.vision.kg8.o(r3, r4, r0)
            goto L_0x006f
        L_0x0028:
            java.lang.String r4 = "AudioFocus: received AUDIOFOCUS_GAIN "
            com.oplus.aiunit.vision.kg8.e(r3, r4, r0)
            goto L_0x006f
        L_0x002e:
            java.lang.String r5 = "AudioFocus: received AUDIOFOCUS_LOSS"
            com.oplus.aiunit.vision.kg8.e(r3, r5, r0)
            r4.O1()
            goto L_0x006f
        L_0x0037:
            java.lang.String r5 = "AudioFocus: received AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK"
            com.oplus.aiunit.vision.kg8.e(r3, r5, r0)
            androidx.fragment.app.FragmentActivity r5 = r4.getActivity()
            android.content.ContentResolver r5 = r5.getContentResolver()
            r2 = 0
            java.lang.String r3 = "accessibility_enabled"
            int r3 = android.provider.Settings.Secure.getInt(r5, r3, r2)     // Catch: Exception -> 0x0061
            if (r3 != r1) goto L_0x004f
            r3 = r1
            goto L_0x0050
        L_0x004f:
            r3 = r2
        L_0x0050:
            if (r3 == 0) goto L_0x0069
            java.lang.String r3 = "enabled_accessibility_services"
            java.lang.String r5 = android.provider.Settings.Secure.getString(r5, r3)     // Catch: Exception -> 0x0061
            java.lang.String r3 = "com.google.android.marvin.talkback/com.google.android.marvin.talkback.TalkBackService"
            boolean r5 = r5.contains(r3)     // Catch: Exception -> 0x0061
            if (r5 == 0) goto L_0x0069
            goto L_0x006a
        L_0x0061:
            r5 = move-exception
            java.lang.String r1 = "isTalkbackEnabled, Exception: "
            java.lang.String r3 = "VideoUtils"
            com.oplus.aiunit.vision.mq1.b(r1, r5, r3, r0)
        L_0x0069:
            r1 = r2
        L_0x006a:
            if (r1 != 0) goto L_0x006f
            r4.O1()
        L_0x006f:
            return
        L_0x0070:
            com.oplusos.vfxsdk.doodleengine.stylus.StylusManager r4 = (com.oplusos.vfxsdk.doodleengine.stylus.StylusManager) r4
            int r0 = com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.D
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "focusChange: "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "PAINT:StylusManager"
            android.util.Log.d(r2, r0)
            if (r5 != r1) goto L_0x008f
            goto L_0x0097
        L_0x008f:
            boolean r5 = r4.c
            if (r5 == 0) goto L_0x009a
            boolean r5 = r4.d
            if (r5 == 0) goto L_0x009a
        L_0x0097:
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L_0x009b
        L_0x009a:
            r5 = 0
        L_0x009b:
            r4.o = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oed.onAudioFocusChange(int):void");
    }
}
