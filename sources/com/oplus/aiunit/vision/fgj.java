package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.bsc;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.yq4;
import com.oplus.gallery.business_lib.cache.CacheType;
import com.oplus.gallery.framework.abilities.caching.ResultCode;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import java.util.EnumMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.apache.commons.codec.language.Soundex;

/* compiled from: ScreenNailCache.kt */
/* loaded from: classes9.dex */
public final class fgj implements g5a.b {

    /* renamed from: a  reason: collision with root package name */
    public final n7a f4124a;
    public final bsc b;

    /* compiled from: ScreenNailCache.kt */
    @Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "重构", imports = {}))
    /* loaded from: classes9.dex */
    public static final class a implements gic {

        /* renamed from: a  reason: collision with root package name */
        public final fue f4125a;
        public final CacheType b;
        public final int c;
        public final float d;

        public a(fue fue, CacheType cacheType, int i, float f) {
            Intrinsics.checkNotNullParameter(fue, "path");
            Intrinsics.checkNotNullParameter(cacheType, "type");
            this.f4125a = fue;
            this.b = cacheType;
            this.c = i;
            this.d = f;
        }

        @Override // com.oplus.aiunit.vision.gic
        public final CacheType a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.gic
        public final String b() {
            return "";
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0005: IGET  (r1v0 int A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.fgj$a A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.fgj.a.c int), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: com.oplus.gallery.business_lib.cache.CacheType : 0x000f: IGET  (r2v0 com.oplus.gallery.business_lib.cache.CacheType A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.fgj$a A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.fgj.a.b com.oplus.gallery.business_lib.cache.CacheType), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: com.oplus.aiunit.vision.fue : 0x0017: IGET  (r2v1 com.oplus.aiunit.vision.fue A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.fgj$a A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.fgj.a.a com.oplus.aiunit.vision.fue), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: float : 0x001f: IGET  (r3v1 float A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.fgj$a A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.fgj.a.d float)] */
        @Override // com.oplus.aiunit.vision.gic
        public final byte[] c() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append(Soundex.SILENT_MARKER);
            sb.append(this.b);
            sb.append(Soundex.SILENT_MARKER);
            sb.append(this.f4125a);
            sb.append(Soundex.SILENT_MARKER);
            sb.append(this.d);
            byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4125a, aVar.f4125a) && this.b == aVar.b && this.c == aVar.c && Float.compare(this.d, aVar.d) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Float.hashCode(this.d) + l65.a(this.c, (hashCode + (this.f4125a.hashCode() * 31)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BriefImageCacheKey(path=");
            sb.append(this.f4125a);
            sb.append(", type=");
            sb.append(this.b);
            sb.append(", imageType=");
            sb.append(this.c);
            sb.append(", inBlurRadius=");
            return tue.b(sb, this.d, ')');
        }
    }

    /* compiled from: ScreenNailCache.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<Bitmap, Bitmap> {
        final /* synthetic */ gic $mediaCacheKey;
        final /* synthetic */ fgj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fgj fgj, gic gic) {
            super(1);
            this.this$0 = fgj;
            this.$mediaCacheKey = gic;
        }

        public final Bitmap invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "it");
            if (!bitmap.isRecycled()) {
                return w42.a(bitmap);
            }
            bsc bsc = this.this$0.b;
            gic gic = this.$mediaCacheKey;
            bsc.getClass();
            Intrinsics.checkNotNullParameter(gic, "cacheKey");
            ReentrantReadWriteLock.WriteLock writeLock = bsc.e.writeLock();
            Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
            writeLock.lock();
            try {
                kg8.i("MemCacheManager", new esc(bsc, gic), 2);
                CacheType a2 = gic.a();
                EnumMap enumMap = bsc.d;
                Object obj = enumMap.get(a2);
                if (obj == null) {
                    obj = bsc.a(a2);
                    enumMap.put((EnumMap) a2, (CacheType) obj);
                }
                bsc.a aVar = (bsc.a) obj;
                Object remove = aVar.remove(bsc.b(gic));
                if (remove == null) {
                    remove = null;
                }
                if (remove instanceof Bitmap) {
                    aVar.f = RangesKt.coerceAtLeast(aVar.f - ((Bitmap) remove).getByteCount(), 0);
                }
                return null;
            } finally {
                writeLock.unlock();
            }
        }
    }

    /* compiled from: ScreenNailCache.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $key;
        final /* synthetic */ gic $mediaCacheKey;
        final /* synthetic */ zu2 $options;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zu2 zu2, lu2 lu2, gic gic) {
            super(0);
            this.$options = zu2;
            this.$key = lu2;
            this.$mediaCacheKey = gic;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmap] no cache, type:" + this.$options.b + ", key=" + this.$key + ", realKey:" + this.$mediaCacheKey.b();
        }
    }

    /* compiled from: ScreenNailCache.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lu2 lu2) {
            super(0);
            this.$key = lu2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmap] mediaCacheKey not found, key=" + this.$key;
        }
    }

    /* compiled from: ScreenNailCache.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $cacheKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(lu2 lu2) {
            super(0);
            this.$cacheKey = lu2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Not support key " + this.$cacheKey;
        }
    }

    public fgj(yq4.a aVar, bsc bsc) {
        Intrinsics.checkNotNullParameter(aVar, "configStrategy");
        Intrinsics.checkNotNullParameter(bsc, "memCacheManager");
        this.f4124a = aVar;
        this.b = bsc;
    }

    @VisibleForTesting(otherwise = 2)
    public static gic e(lu2 lu2, zu2 zu2) {
        cwb cwb;
        fue fue;
        Intrinsics.checkNotNullParameter(lu2, "cacheKey");
        Intrinsics.checkNotNullParameter(zu2, "option");
        if (!(lu2 instanceof cwb) || (fue = (cwb = (cwb) lu2).f3020a) == null) {
            return null;
        }
        String str = cwb.c;
        if (t0d.j(str) || z1n.i(fue)) {
            long j = cwb.b;
            if (j == 0) {
                return new a(fue, CacheType.SCREEN_NAIL_BLOB_CACHE, zu2.f13138a, zu2.e);
            }
            return new ora(fue, CacheType.SCREEN_NAIL_BLOB_CACHE, zu2.f13138a, j);
        } else if (t0d.n(str) || z1n.j(fue)) {
            return new ffn(fue, CacheType.SCREEN_NAIL_BLOB_CACHE, zu2.f13138a, cwb.b, zu2.d, cwb.h, null);
        } else {
            kg8.s("ScreenNailCache", 3, null, new e(lu2), 4);
            return null;
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0069 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x006c */
    /* JADX DEBUG: Multi-variable search result rejected for r8v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.g5a.b
    public final Bitmap a(lu2 lu2, zu2 zu2) {
        boolean z;
        Bitmap a2;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(lu2, "key");
        Intrinsics.checkNotNullParameter(zu2, "options");
        gic e2 = e(lu2, zu2);
        if (e2 == null) {
            kg8.s("ScreenNailCache", 3, null, new d(lu2), 4);
            return null;
        }
        StorageType storageType = zu2.b;
        Intrinsics.checkNotNullParameter(storageType, "<this>");
        if (storageType == StorageType.MEMORY_AND_DISK || storageType == StorageType.MEMORY_ONLY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b bVar = new b(this, e2);
            bsc bsc = this.b;
            bsc.getClass();
            Intrinsics.checkNotNullParameter(e2, "cacheKey");
            ReentrantReadWriteLock.ReadLock readLock = bsc.e.readLock();
            Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
            readLock.lock();
            try {
                bsc.a aVar = (bsc.a) bsc.d.get(e2.a());
                if (aVar != null) {
                    bitmap = aVar.get(bsc.b(e2));
                } else {
                    bitmap = null;
                }
                if (bitmap == null) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    Bitmap invoke = bVar.invoke((b) bitmap);
                    if (invoke != null) {
                        bitmap = invoke;
                    }
                }
                readLock.unlock();
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    return bitmap2;
                }
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
        if (e8k.b(storageType) && (a2 = sk5.a(e2)) != null) {
            return a2;
        }
        kg8.c("ScreenNailCache", 3, new c(zu2, lu2, e2));
        return null;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.g5a.b
    public final bv2 b(lu2 lu2, Bitmap bitmap, zu2 zu2) {
        boolean z;
        ResultCode resultCode;
        Intrinsics.checkNotNullParameter(lu2, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(zu2, "options");
        gic e2 = e(lu2, zu2);
        if (e2 == null) {
            kg8.s("ScreenNailCache", 3, null, new kgj(lu2), 4);
            return new bv2(ResultCode.KEY_NOT_SUPPORT, null);
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        StorageType storageType = zu2.b;
        Intrinsics.checkNotNullParameter(storageType, "<this>");
        boolean z2 = false;
        if (storageType == StorageType.MEMORY_AND_DISK || storageType == StorageType.MEMORY_ONLY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bsc bsc = this.b;
            bsc.getClass();
            Intrinsics.checkNotNullParameter(e2, "cacheKey");
            ReentrantReadWriteLock.WriteLock writeLock = bsc.e.writeLock();
            Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
            writeLock.lock();
            try {
                if (bsc.c(e2, bitmap, false)) {
                    writeLock.unlock();
                } else {
                    CacheType a2 = e2.a();
                    EnumMap enumMap = bsc.d;
                    Object obj = enumMap.get(a2);
                    if (obj == null) {
                        obj = bsc.a(a2);
                        enumMap.put((EnumMap) a2, (CacheType) obj);
                    }
                    bsc.a aVar = (bsc.a) obj;
                    String b2 = bsc.b(e2);
                    if (bitmap != null) {
                        kg8.i("MemCacheManager", new csc(b2), 2);
                        aVar.put(b2, bitmap);
                        aVar.f += bitmap.getByteCount();
                    } else {
                        kg8.i("MemCacheManager", new dsc(b2), 2);
                        Object remove = aVar.remove(b2);
                        if (remove instanceof Bitmap) {
                            aVar.f = RangesKt.coerceAtLeast(aVar.f - ((Bitmap) remove).getByteCount(), 0);
                        }
                    }
                    writeLock.unlock();
                    z2 = true;
                }
                booleanRef.element = z2;
                kg8.c("ScreenNailCache", 3, new igj(booleanRef, lu2, e2));
            } catch (Throwable th) {
                writeLock.unlock();
                throw th;
            }
        }
        if (e8k.b(storageType)) {
            sk5.c(e2, bitmap, zu2, this.f4124a);
            booleanRef.element = booleanRef.element;
            kg8.c("ScreenNailCache", 3, new jgj(true, lu2, e2));
        }
        if (booleanRef.element) {
            resultCode = ResultCode.SUCCESS;
        } else {
            resultCode = ResultCode.OPTION_NOT_SUPPORT;
        }
        return new bv2(resultCode, lu2);
    }

    @Override // com.oplus.aiunit.vision.g5a.b
    public final Boolean c(cwb cwb, zu2 zu2, ai2 ai2) {
        Intrinsics.checkNotNullParameter(cwb, "key");
        Intrinsics.checkNotNullParameter(zu2, "options");
        Intrinsics.checkNotNullParameter(ai2, "outPutBuffer");
        if (!e8k.b(zu2.b)) {
            kg8.H("ScreenNailCache", 3, new ggj(cwb));
            return Boolean.FALSE;
        }
        gic e2 = e(cwb, zu2);
        if (e2 != null) {
            return Boolean.valueOf(bl5.g(e2, ai2));
        }
        kg8.s("ScreenNailCache", 3, null, new hgj(cwb), 4);
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.g5a.b
    public final Long d(lu2 lu2, zu2 zu2) {
        Intrinsics.checkNotNullParameter(lu2, "cacheKey");
        Intrinsics.checkNotNullParameter(zu2, "option");
        gic e2 = e(lu2, zu2);
        if (e2 != null) {
            return Long.valueOf(xw4.d(e2.c()));
        }
        return null;
    }
}
