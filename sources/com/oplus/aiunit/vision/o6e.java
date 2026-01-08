package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVideoEditWatermarkConverter.kt */
@SourceDebugExtension({"SMAP\nOliveVideoEditWatermarkConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVideoEditWatermarkConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/OliveVideoEditWatermarkConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,366:1\n1#2:367\n1864#3,3:368\n29#4:371\n29#4:373\n81#5:372\n81#5:374\n*S KotlinDebug\n*F\n+ 1 OliveVideoEditWatermarkConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/OliveVideoEditWatermarkConverter\n*L\n171#1:368,3\n177#1:371\n191#1:373\n177#1:372\n191#1:374\n*E\n"})
/* loaded from: classes10.dex */
public final class o6e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7904a;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: OliveVideoEditWatermarkConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tt7 $cacheDirectory;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tt7 tt7) {
            super(0);
            this.$cacheDirectory = tt7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCacheDirectory] olive video watermark cache directory: " + que.b.a(this.$cacheDirectory.f()) + ", mkdirs failed";
        }
    }

    /* compiled from: OliveVideoEditWatermarkConverter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Pattern> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("-?\\d+\\.?\\d*");
        }
    }

    public o6e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7904a = context;
    }

    public static tt7 a() {
        tt7 tt7 = new tt7(OplusEnvironment.c(), "watermark_cache_dir");
        if (!tt7.e() && !tt7.x()) {
            kg8.s("OliveVideoEditWatermarkConverter", 3, null, new a(tt7), 4);
        }
        return tt7;
    }
}
