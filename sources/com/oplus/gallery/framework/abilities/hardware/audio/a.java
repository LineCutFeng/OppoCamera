package com.oplus.gallery.framework.abilities.hardware.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.bd1;
import com.oplus.aiunit.vision.cd1;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.w0b;
import com.oplus.aiunit.vision.x0b;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.audio.a;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: AudioVolumeControllerImpl.java */
/* loaded from: classes9.dex */
public final class a implements IAudioVolumeController, AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14142a;
    public final b b;
    public final AudioManager d;
    public IAudioVolumeController.AudioState i;
    public final CopyOnWriteArraySet<IAudioVolumeController.a> e = new CopyOnWriteArraySet<>();
    public final bd1 f = new bd1(this);
    public boolean g = false;
    public boolean h = true;
    public IAudioVolumeController.RingerState j = IAudioVolumeController.RingerState.NORMAL;
    public final AudioFocusRequest c = new AudioFocusRequest.Builder(2).setOnAudioFocusChangeListener(this).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).build();

    public a(Context context, b bVar, boolean z) {
        IAudioVolumeController.AudioState audioState = IAudioVolumeController.AudioState.AUDIO_STATE_MUTE;
        this.i = audioState;
        this.f14142a = context;
        this.b = bVar;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.d = audioManager;
        n(audioManager.getRingerMode());
        if (z) {
            b();
        } else if (j() > 0) {
            this.i = IAudioVolumeController.AudioState.AUDIO_STATE_NORMAL;
        } else {
            this.i = audioState;
        }
        BuildersKt.launch(y41.f12395a, Dispatchers.getDefault(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.gd1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                a aVar = a.this;
                aVar.getClass();
                IAudioVolumeController.AudioMode audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_SPEAKER;
                AudioManager audioManager2 = aVar.d;
                if (audioManager2 == null) {
                    return null;
                }
                AudioDeviceInfo[] devices = audioManager2.getDevices(2);
                if (aVar.l(8, devices) || aVar.l(7, devices)) {
                    audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_BLUETOOTH;
                } else if (aVar.l(3, devices)) {
                    audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_WIRED_HEADSET;
                }
                BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003e: INVOKE  
                      (wrap: com.oplus.aiunit.vision.y41 : 0x0031: SGET  (r5v4 com.oplus.aiunit.vision.y41 A[REMOVE]) =  com.oplus.aiunit.vision.y41.a com.oplus.aiunit.vision.y41)
                      (wrap: kotlinx.coroutines.MainCoroutineDispatcher : 0x0033: INVOKE  (r0v3 kotlinx.coroutines.MainCoroutineDispatcher A[REMOVE]) =  type: STATIC call: kotlinx.coroutines.Dispatchers.getMain():kotlinx.coroutines.MainCoroutineDispatcher)
                      (wrap: kotlinx.coroutines.CoroutineStart : 0x0037: SGET  (r1v0 kotlinx.coroutines.CoroutineStart A[REMOVE]) =  kotlinx.coroutines.CoroutineStart.DEFAULT kotlinx.coroutines.CoroutineStart)
                      (wrap: com.oplus.aiunit.vision.hd1 : 0x003b: CONSTRUCTOR  (r2v0 com.oplus.aiunit.vision.hd1 A[REMOVE]) = 
                      (r3v1 'aVar' com.oplus.gallery.framework.abilities.hardware.audio.a)
                      (r4v3 'audioMode' com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController$AudioMode)
                     call: com.oplus.aiunit.vision.hd1.<init>(com.oplus.gallery.framework.abilities.hardware.audio.a, com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController$AudioMode):void type: CONSTRUCTOR)
                     type: STATIC call: kotlinx.coroutines.BuildersKt.launch(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2):kotlinx.coroutines.Job in method: com.oplus.aiunit.vision.gd1.invoke(java.lang.Object, java.lang.Object):java.lang.Object, file: classes9.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.hd1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 19 more
                    */
                /*
                    this = this;
                    kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    com.oplus.gallery.framework.abilities.hardware.audio.a r3 = com.oplus.gallery.framework.abilities.hardware.audio.a.this
                    r3.getClass()
                    com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController$AudioMode r4 = com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.AudioMode.AUDIO_MODE_SPEAKER
                    android.media.AudioManager r5 = r3.d
                    if (r5 != 0) goto L_0x0010
                    goto L_0x0041
                L_0x0010:
                    r0 = 2
                    android.media.AudioDeviceInfo[] r5 = r5.getDevices(r0)
                    r0 = 8
                    boolean r0 = r3.l(r0, r5)
                    if (r0 != 0) goto L_0x002f
                    r0 = 7
                    boolean r0 = r3.l(r0, r5)
                    if (r0 == 0) goto L_0x0025
                    goto L_0x002f
                L_0x0025:
                    r0 = 3
                    boolean r5 = r3.l(r0, r5)
                    if (r5 == 0) goto L_0x0031
                    com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController$AudioMode r4 = com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.AudioMode.AUDIO_MODE_WIRED_HEADSET
                    goto L_0x0031
                L_0x002f:
                    com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController$AudioMode r4 = com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.AudioMode.AUDIO_MODE_BLUETOOTH
                L_0x0031:
                    com.oplus.aiunit.vision.y41 r5 = com.oplus.aiunit.vision.y41.f12395a
                    kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                    kotlinx.coroutines.CoroutineStart r1 = kotlinx.coroutines.CoroutineStart.DEFAULT
                    com.oplus.aiunit.vision.hd1 r2 = new com.oplus.aiunit.vision.hd1
                    r2.<init>(r3, r4)
                    kotlinx.coroutines.BuildersKt.launch(r5, r0, r1, r2)
                L_0x0041:
                    r3 = 0
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gd1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void a() {
        this.i = IAudioVolumeController.AudioState.AUDIO_STATE_NORMAL;
        this.e.forEach(new x0b(this, 1));
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void b() {
        this.i = IAudioVolumeController.AudioState.AUDIO_STATE_MUTE;
        this.e.forEach(new w0b(this, 1));
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    @NonNull
    public final IAudioVolumeController.AudioState c() {
        return this.i;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void d(boolean z) {
        this.h = z;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void e(@NonNull IAudioVolumeController.a aVar) {
        this.e.remove(aVar);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void f() {
        this.g = false;
        m();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void g() {
        this.g = true;
        m();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void h(@NonNull IAudioVolumeController.a aVar) {
        this.e.add(aVar);
        aVar.c(this.i, IAudioVolumeController.AudioMode.AUDIO_MODE_INVALID);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void i() {
        b bVar = this.b;
        bVar.getClass();
        Context context = this.f14142a;
        Intrinsics.checkNotNullParameter(context, "context");
        bd1 bd1 = this.f;
        Intrinsics.checkNotNullParameter(bd1, "listener");
        fw4.g(tfj.h(Dispatchers.INSTANCE), new c(bVar, bd1, context), 1);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final int j() {
        AudioManager audioManager = this.d;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController
    public final void k() {
        b bVar = this.b;
        bVar.getClass();
        Context context = this.f14142a;
        Intrinsics.checkNotNullParameter(context, "context");
        bd1 bd1 = this.f;
        Intrinsics.checkNotNullParameter(bd1, "listener");
        fw4.g(tfj.h(Dispatchers.INSTANCE), new Function0<Unit>(bd1, context) { // from class: com.oplus.gallery.framework.abilities.hardware.audio.HardwareAudioVolumeImpl$registerReceiverIfNecessary$1
            final /* synthetic */ Context $context;
            final /* synthetic */ b.a $listener;

            {
                this.$listener = r2;
                this.$context = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                final b bVar2 = b.this;
                final b.a aVar = this.$listener;
                final Context context2 = this.$context;
                qi8.b("HardwareAudioVolumeImpl - registerReceiver", new Function0<Unit>() { // from class: com.oplus.gallery.framework.abilities.hardware.audio.HardwareAudioVolumeImpl$registerReceiverIfNecessary$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        b bVar3 = bVar2;
                        b.a aVar2 = aVar;
                        Context context3 = context2;
                        synchronized (bVar3) {
                            if (!bVar3.i.contains(aVar2)) {
                                bVar3.i.add(aVar2);
                            }
                            if (bVar3.h == null) {
                                bVar3.h = new HardwareAudioVolumeImpl$registerReceiverIfNecessary$1$1$1$2(bVar3);
                                nf2 nf2 = nf2.f7573a;
                                Context applicationContext = context3.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                BroadcastReceiver broadcastReceiver = bVar3.h;
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                                intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
                                intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
                                intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                                intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
                                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                                Unit unit = Unit.INSTANCE;
                                nf2.getClass();
                                nf2.h(applicationContext, broadcastReceiver, intentFilter);
                            }
                        }
                    }
                });
            }
        }, 1);
    }

    public final boolean l(int i, AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr == null) {
            audioDeviceInfoArr = this.d.getDevices(2);
        }
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (audioDeviceInfo.getType() == i) {
                return true;
            }
        }
        return false;
    }

    public final void m() {
        boolean z = this.h;
        AudioFocusRequest audioFocusRequest = this.c;
        AudioManager audioManager = this.d;
        if (!z || !this.g || this.i != IAudioVolumeController.AudioState.AUDIO_STATE_NORMAL) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        } else {
            audioManager.requestAudioFocus(audioFocusRequest);
        }
    }

    public final void n(int i) {
        if (this.j.getRingerMode() != i) {
            IAudioVolumeController.RingerState ringerState = null;
            kg8.e("AudioVolumeControllerImpl", "[updateRingerState] ringerState changed currentRingerState = " + this.j + "(" + this.j.getRingerMode() + "), ringerMode = " + i, null);
            IAudioVolumeController.RingerState.Companion.getClass();
            if (i == 0) {
                ringerState = IAudioVolumeController.RingerState.SILENT;
            } else if (i == 1) {
                ringerState = IAudioVolumeController.RingerState.VIBRATE;
            } else if (i != 2) {
                kg8.u("RingerState", null, new d(i), 2);
            } else {
                ringerState = IAudioVolumeController.RingerState.NORMAL;
            }
            if (ringerState != null) {
                this.j = ringerState;
            }
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        if (this.h) {
            if (i == -2 || i == -1) {
                b();
                this.e.forEach(new cd1());
            } else if (i == 1 || i == 2) {
                a();
                g();
            }
        }
    }
}
