package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.framework.datatmp.R$array;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ExifEntryExt.kt */
@SourceDebugExtension({"SMAP\nExifEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExifEntryExt.kt\ncom/oplus/gallery/business_lib/util/ExifEntryExtKt\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,71:1\n26#2:72\n*S KotlinDebug\n*F\n+ 1 ExifEntryExt.kt\ncom/oplus/gallery/business_lib/util/ExifEntryExtKt\n*L\n32#1:72\n*E\n"})
/* loaded from: classes8.dex */
public final class pd7 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f8442a;

    /* compiled from: ExifEntryExt.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.LongRef $tagFlags;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.LongRef longRef) {
            super(0);
            this.$tagFlags = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateExifTagFlags], oldTagFlags=" + rr4.a(Long.valueOf(this.$tagFlags.element)) + ", newTagFlags=" + rr4.a(Long.valueOf(this.$tagFlags.element));
        }
    }

    static {
        Context context = zt4.f13129a;
        String[] strArr = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Resources resources = context.getResources();
        if (resources != null) {
            strArr = resources.getStringArray(R$array.base_tagflags_prefixes);
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        f8442a = strArr;
    }

    public static final long a(b.c cVar, long j, long j2) {
        boolean z;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        String str = cVar.F;
        long c = ae7.c(str, f8442a);
        Ref.LongRef longRef = new Ref.LongRef();
        if (c != -1) {
            Intrinsics.checkNotNull(str);
            if ((StringsKt__StringsKt.contains$default(str, "_" + c, false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(str, String.valueOf(c), false, 2, (Object) null))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                longRef.element = (j | c) & (~j2);
                kg8.c("ExifUtils", 5, new a(longRef));
                Intrinsics.checkNotNull(str);
                str = StringsKt__StringsJVMKt.replace$default(str, "_" + c, "_" + longRef.element, false, 4, (Object) null);
            }
        }
        cVar.F = str;
        return longRef.element;
    }

    public static /* synthetic */ long b(b.c cVar, long j, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return a(cVar, 0, j);
    }
}
