package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.support.v4.media.session.PlaybackStateCompat;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.framework.datatmp.R$array;
import java.io.FileDescriptor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PortraitBlurAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class njh extends fl implements xia {
    public final Context b;
    public h7a d;
    public final Lazy c = LazyKt.lazy(c.INSTANCE);
    public final njh e = this;

    /* compiled from: PortraitBlurAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isPortraitBlurPhoto, system not support PortraitBlur, return false";
        }
    }

    /* compiled from: PortraitBlurAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isPortraitBlurPhoto, not found. e=" + this.$it;
        }
    }

    /* compiled from: PortraitBlurAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String[]> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getStringArray(R$array.base_tagflags_prefixes);
        }
    }

    public njh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.xia
    public final Boolean A0(long j, long j2, boolean z) {
        Object obj;
        Unit unit;
        if (!z) {
            return Boolean.FALSE;
        }
        h7a h7a = this.d;
        boolean z2 = false;
        if (h7a != null) {
            z2 = Intrinsics.areEqual(h7a.l6("feature_is_support_portraitblur", false), Boolean.TRUE);
        }
        if (!z2) {
            kg8.H("PortraitBlurAbilityImpl", 3, a.INSTANCE);
            return Boolean.FALSE;
        } else if (j2 != -1 && (j2 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            return Boolean.TRUE;
        } else {
            Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j);
            Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
            try {
                Result.Companion companion = Result.Companion;
                ParcelFileDescriptor openFileDescriptor = this.b.getContentResolver().openFileDescriptor(withAppendedId, "r");
                if (openFileDescriptor != null) {
                    ExifInterface exifInterface = new ExifInterface(openFileDescriptor.getFileDescriptor());
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    String[] strArr = (String[]) this.c.getValue();
                    Intrinsics.checkNotNullExpressionValue(strArr, "<get-tagFlagsPrefixes>(...)");
                    long b2 = ae7.b(exifInterface, fileDescriptor, strArr);
                    if (b2 == -1 || (b2 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) != PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(openFileDescriptor, null);
                        unit = Unit.INSTANCE;
                    } else {
                        Boolean bool = Boolean.TRUE;
                        CloseableKt.closeFinally(openFileDescriptor, null);
                        return bool;
                    }
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.s("PortraitBlurAbilityImpl", 3, null, new b(r6), 4);
            }
            return Boolean.FALSE;
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.d = (h7a) ((AppAbilityBrokerImpl) z1a).c(h7a.class);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        h7a h7a = this.d;
        if (h7a != null) {
            h7a.close();
        }
        this.d = null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
