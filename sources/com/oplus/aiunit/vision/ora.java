package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaCacheKey.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public final class ora implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final fue f8182a;
    public final CacheType b;
    public final int c;
    public final long d;
    public final Rect e;
    public final String f;
    public final Lazy g;

    /* compiled from: MediaCacheKey.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ora this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ora ora) {
            super(0);
            this.this$0 = ora;
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: com.oplus.gallery.business_lib.cache.CacheType : 0x0007: IGET  (r1v1 com.oplus.gallery.business_lib.cache.CacheType A[REMOVE]) = 
          (wrap: com.oplus.aiunit.vision.ora : 0x0005: IGET  (r1v0 com.oplus.aiunit.vision.ora A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.ora$a A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.ora.a.this$0 com.oplus.aiunit.vision.ora)
         com.oplus.aiunit.vision.ora.b com.oplus.gallery.business_lib.cache.CacheType), (wrap: char : ?: SGET   com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR char), (wrap: long : 0x0017: INVOKE  (r1v3 long A[REMOVE]) = 
          (wrap: byte[] : 0x0013: INVOKE  (r3v2 byte[] A[REMOVE]) = 
          (wrap: com.oplus.aiunit.vision.ora : 0x0011: IGET  (r3v1 com.oplus.aiunit.vision.ora A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.ora$a A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.ora.a.this$0 com.oplus.aiunit.vision.ora)
         type: VIRTUAL call: com.oplus.aiunit.vision.ora.c():byte[])
         type: STATIC call: com.oplus.aiunit.vision.xw4.d(byte[]):long)] */
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.this$0.b);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            sb.append(xw4.d(this.this$0.c()));
            return sb.toString();
        }
    }

    public ora(fue fue, CacheType cacheType, int i, long j, Rect rect, String str) {
        Intrinsics.checkNotNullParameter(fue, "filePath");
        Intrinsics.checkNotNullParameter(cacheType, "type");
        this.f8182a = fue;
        this.b = cacheType;
        this.c = i;
        this.d = j;
        this.e = rect;
        this.f = str;
        this.g = LazyKt.lazy(new a(this));
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return (String) this.g.getValue();
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0013: IGET  (r6v0 int A[REMOVE]) = (r4v0 android.graphics.Rect) android.graphics.Rect.left int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x001d: IGET  (r7v0 int A[REMOVE]) = (r4v0 android.graphics.Rect) android.graphics.Rect.top int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x0025: IGET  (r7v1 int A[REMOVE]) = (r4v0 android.graphics.Rect) android.graphics.Rect.right int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x002d: IGET  (r4v3 int A[REMOVE]) = (r4v0 android.graphics.Rect) android.graphics.Rect.bottom int)] */
    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        String str;
        fue fue = this.f8182a;
        long j = this.d;
        String valueOf = String.valueOf(this.c);
        Rect rect = this.e;
        if (rect != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(rect.left);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rect.top);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rect.right);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rect.bottom);
            str = sb.toString();
        } else {
            str = null;
        }
        return zk2.g(fue, j, valueOf, str, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ora)) {
            return false;
        }
        ora ora = (ora) obj;
        if (Intrinsics.areEqual(this.f8182a, ora.f8182a) && this.b == ora.b && this.c == ora.c && this.d == ora.d && Intrinsics.areEqual(this.e, ora.e) && Intrinsics.areEqual(this.f, ora.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.d, l65.a(this.c, (this.b.hashCode() + (this.f8182a.hashCode() * 31)) * 31, 31), 31);
        int i2 = 0;
        Rect rect = this.e;
        if (rect == null) {
            i = 0;
        } else {
            i = rect.hashCode();
        }
        int i3 = (a2 + i) * 31;
        String str = this.f;
        if (str != null) {
            i2 = str.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageCacheKey(filePath=");
        sb.append(this.f8182a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", imageType=");
        sb.append(this.c);
        sb.append(", dateModifiedInSec=");
        sb.append(this.d);
        sb.append(", cropRect=");
        sb.append(this.e);
        sb.append(", codecType=");
        return q15.a(sb, this.f, ')');
    }

    public /* synthetic */ ora(fue fue, CacheType cacheType, int i, long j) {
        this(fue, cacheType, i, j, null, null);
    }
}
