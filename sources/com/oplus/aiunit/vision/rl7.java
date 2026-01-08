package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$array;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ExtTagFlagsParser.kt */
@SourceDebugExtension({"SMAP\nExtTagFlagsParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtTagFlagsParser.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExtTagFlagsParser\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,170:1\n29#2:171\n81#3:172\n*S KotlinDebug\n*F\n+ 1 ExtTagFlagsParser.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExtTagFlagsParser\n*L\n61#1:171\n61#1:172\n*E\n"})
/* loaded from: classes9.dex */
public final class rl7 {

    /* renamed from: a  reason: collision with root package name */
    public static final rl7 f9527a = new rl7();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);

    /* compiled from: ExtTagFlagsParser.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            rl7.f9527a.getClass();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String[] i = qxi.i(R$array.support_blur_edit_after_share_series, context);
            String i2 = bq4.i("market_name", null);
            if (i2 != null) {
                for (String str : i) {
                    Set<? extends String> set = CollectionsKt.toSet(StringsKt__StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null));
                    if (set.contains(i2)) {
                        return set;
                    }
                }
            }
            return SetsKt.emptySet();
        }
    }

    /* compiled from: ExtTagFlagsParser.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Set<? extends String>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return ArraysKt.toSet(qxi.i(R$array.force_optimize_lhdr_meta_version, context));
        }
    }
}
