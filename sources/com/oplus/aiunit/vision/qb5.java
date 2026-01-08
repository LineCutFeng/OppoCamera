package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.ColorInt;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.foundation.util.multiprocess.ITransBitmap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultPageTransitionMaker.kt */
@SourceDebugExtension({"SMAP\nDefaultPageTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultPageTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/DefaultPageTransitionMaker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,108:1\n1#2:109\n28#3:110\n*S KotlinDebug\n*F\n+ 1 DefaultPageTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/DefaultPageTransitionMaker\n*L\n58#1:110\n*E\n"})
/* loaded from: classes8.dex */
public final class qb5 implements r2h {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8899a;
    public final int b;
    public final int c;

    /* compiled from: DefaultPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends com.oplus.gallery.basebiz.transition.b {
        public final xx0<Color> c;
        public final xx0<Rect> d;

        public a(BitmapDrawable bitmapDrawable, @ColorInt int i, @ColorInt int i2) {
            super(null);
            Color valueOf = Color.valueOf(i);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            Color valueOf2 = Color.valueOf(i2);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            this.c = new xx0<>(300, 0, new Color[]{valueOf, valueOf2}, null, null, null, null, 0.0f, 0.0f, 0, 1018);
            this.d = new xx0<>(300, 0, new Rect[]{new Rect(), new Rect()}, null, null, null, bitmapDrawable, 0.0f, 0.0f, 0, 954);
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Color> a() {
            return this.c;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Rect> b() {
            return this.d;
        }
    }

    /* compiled from: DefaultPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class b extends com.oplus.gallery.basebiz.transition.b {
        public final xx0<Color> c;

        public b() {
            super(null);
            Color valueOf = Color.valueOf(0);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            Color valueOf2 = Color.valueOf(0);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            this.c = new xx0<>(0, 0, new Color[]{valueOf, valueOf2}, null, null, null, null, 0.0f, 0.0f, 0, 1019);
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Color> a() {
            return this.c;
        }
    }

    /* compiled from: DefaultPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ BitmapDrawable $enterThumbnail;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BitmapDrawable bitmapDrawable) {
            super(0);
            this.$enterThumbnail = bitmapDrawable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[make] enterThumbnail=" + this.$enterThumbnail;
        }
    }

    /* compiled from: DefaultPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[make] get enterThumbnail onFailure=" + this.$it;
        }
    }

    public qb5(Application application, @ColorInt int i, @ColorInt int i2) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f8899a = application;
        this.b = i;
        this.c = i2;
    }

    @Override // com.oplus.aiunit.vision.r2h
    public final tum a(Intent intent, Bundle bundle) {
        Object obj;
        BitmapDrawable bitmapDrawable;
        ITransBitmap asInterface;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        BitmapDrawable bitmapDrawable2 = null;
        try {
            Result.Companion companion = Result.Companion;
            IBinder binder = bundle.getBinder("transition_thumbnail");
            if (binder == null || (asInterface = ITransBitmap.Stub.asInterface(binder)) == null || (bitmap = asInterface.getBitmap()) == null) {
                bitmapDrawable = null;
            } else {
                Resources resources = this.f8899a.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                bitmapDrawable = new BitmapDrawable(resources, bitmap);
            }
            obj = Result.m99constructorimpl(bitmapDrawable);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.P("DefaultPageTransitionMaker", null, new d(r1), 2);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmapDrawable2 = obj;
        }
        BitmapDrawable bitmapDrawable3 = bitmapDrawable2;
        boolean z = bundle.getBoolean("key_force_finish_activity", false);
        kg8.i("DefaultPageTransitionMaker", new c(bitmapDrawable3), 2);
        return new tum(new RectF(), false, false, (String) null, z, (com.oplus.gallery.basebiz.transition.b) new a(bitmapDrawable3, this.b, this.c), (com.oplus.gallery.basebiz.transition.b) new b(), 2);
    }

    @Override // com.oplus.aiunit.vision.r2h
    public final boolean b(Intent intent, Bundle bundle, InvokeFrom invokeFrom) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(invokeFrom, "invokeFrom");
        return true;
    }
}
