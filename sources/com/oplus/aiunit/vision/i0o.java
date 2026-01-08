package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkTrackHelper.kt */
/* loaded from: classes10.dex */
public final class i0o {

    /* compiled from: WatermarkTrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.track.WatermarkTrackHelper$trackPrivacyWatermarkData$1$1", f = "WatermarkTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/track/WatermarkTrackHelper$trackPrivacyWatermarkData$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,251:1\n29#2:252\n81#3:253\n*S KotlinDebug\n*F\n+ 1 WatermarkTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/track/WatermarkTrackHelper$trackPrivacyWatermarkData$1$1\n*L\n120#1:252\n120#1:253\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $editType;
        final /* synthetic */ isn $imagePack;
        final /* synthetic */ c4i $params;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c4i c4i, isn isn, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$params = c4i;
            this.$imagePack = isn;
            this.$editType = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$params, this.$imagePack, this.$editType, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            String str;
            String str2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(aqa.class);
                } else {
                    autoCloseable = th;
                }
                aqa aqa = (aqa) autoCloseable;
                if (!(aqa == null || (r13 = aqa.u3()) == null)) {
                    c4i c4i = this.$params;
                    isn isn = this.$imagePack;
                    int i = this.$editType;
                    try {
                        int i2 = c.b[c4i.f2642a.ordinal()];
                        int i3 = 1;
                        if (i2 == 1) {
                            str = "register";
                        } else if (i2 == 2) {
                            str = "apply_certificate";
                        } else if (i2 == 3) {
                            str = "custom";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        qlc qlc = isn.b;
                        if (qlc != null) {
                            str2 = qlc.w();
                        } else {
                            str2 = th;
                        }
                        if (str2 == null) {
                            str2 = "";
                        } else {
                            Intrinsics.checkNotNull(str2);
                        }
                        Context context2 = zt4.f13129a;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = th;
                        }
                        String c = c9h.c(context2, str2);
                        if (i != 0) {
                            i3 = 0;
                        }
                        ynm.c(kom.b, "2006025012", "2006025", null, false, new k0o(str, c, i3), 12);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ String $errorMsg;
        final /* synthetic */ int $errorType;
        final /* synthetic */ WatermarkPattern $watermarkType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, String str, WatermarkPattern watermarkPattern) {
            super(1);
            this.$errorType = i;
            this.$errorMsg = str;
            this.$watermarkType = watermarkPattern;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
            singleTrack.putProperty(ProgressHelper.ERROR_TYPE, Integer.valueOf(this.$errorType));
            singleTrack.putProperty("error_msg", this.$errorMsg);
            singleTrack.putProperty("watermark_type", Integer.valueOf(this.$watermarkType.ordinal()));
            singleTrack.save();
        }
    }

    /* compiled from: WatermarkTrackHelper.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5312a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5312a = iArr;
            int[] iArr2 = new int[PrivacyWatermarkStyle.values().length];
            try {
                iArr2[PrivacyWatermarkStyle.REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PrivacyWatermarkStyle.APPLY_CERTIFICATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PrivacyWatermarkStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    @JvmStatic
    public static final void a(isn isn, int i) {
        WatermarkPattern watermarkPattern;
        jsn jsn;
        c4i c4i;
        Intrinsics.checkNotNullParameter(isn, "imagePack");
        nwn i2 = isn.i();
        if (i2 != null) {
            watermarkPattern = i2.f7819a;
        } else {
            watermarkPattern = null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_PRIVACY && (jsn = isn.e) != null && (c4i = jsn.f) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new a(c4i, isn, i, null), 2, null);
        }
    }

    @WorkerThread
    public static void b(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006025", null, false, function1, 12);
    }

    @JvmStatic
    public static final void c(int i, int i2, isn isn) {
        nwn i3;
        qpn qpn;
        Intrinsics.checkNotNullParameter(isn, "imagePack");
        if (!(isn == null || (i3 = isn.i()) == null)) {
            int i4 = c.f5312a[i3.f7819a.ordinal()];
            int i5 = 1;
            if (i4 == 1) {
                jsn jsn = isn.e;
                if (jsn != null) {
                    qpn = jsn.c;
                } else {
                    qpn = null;
                }
                if (qpn == null) {
                    i5 = 0;
                }
                b("2006025011", new g0o(i, i2, i5, i3.b ? 1 : 0, i3.c ? 1 : 0, i3.d ? 1 : 0, i3.e, i3.f));
            } else if (i4 == 2) {
                b("2006025011", new d0o(i, i2, isn));
            } else if (i4 == 3) {
                b("2006025011", new m0o(i, i2, isn));
            }
        }
        a(isn, i);
    }

    @JvmStatic
    public static final void d(int i, String str, WatermarkPattern watermarkPattern) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        Intrinsics.checkNotNullParameter(watermarkPattern, "watermarkType");
        b("2006025011", new b(i, str, watermarkPattern));
    }
}
