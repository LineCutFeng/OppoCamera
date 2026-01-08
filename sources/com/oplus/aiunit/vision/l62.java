package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.LruCache;
import com.oplus.aiunit.vision.j62;
import com.oplus.gallery.foundation.cache.diskcache.Block;
import com.oplus.gallery.foundation.cache.diskcache.BlockCache;
import com.oplus.gallery.foundation.cache.diskcache.Item;
import com.oplus.gallery.framework.datatmp.R$color;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlockCacheService.kt */
@SourceDebugExtension({"SMAP\nBlockCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockCacheService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/BlockCacheService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,731:1\n1855#2,2:732\n1855#2,2:736\n1855#2,2:739\n1855#2:741\n1856#2:744\n1855#2,2:745\n215#3,2:734\n215#3,2:742\n52#4:738\n*S KotlinDebug\n*F\n+ 1 BlockCacheService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/BlockCacheService\n*L\n281#1:732,2\n362#1:736,2\n525#1:739,2\n540#1:741\n540#1:744\n640#1:745,2\n299#1:734,2\n542#1:742,2\n435#1:738\n*E\n"})
/* loaded from: classes8.dex */
public class l62 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6638a;
    public final j62.a b;
    public final int c;
    public final int d;
    public final int f;
    public final a g;
    public final b h;
    public final Paint k;
    public r4a q;
    public final Bitmap.Config e = Bitmap.Config.ARGB_8888;
    public final LinkedHashSet i = new LinkedHashSet();
    public final Canvas j = new Canvas();
    public final ReentrantLock l = new ReentrantLock();
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final Lazy n = LazyKt.lazy(new d(this));
    public final Lazy o = LazyKt.lazy(new j(this));
    public int p = -1;
    public ai2 r = bi2.a(262144);

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public final class a extends LruCache<Integer, Bitmap> {
        public a(int i) {
            super(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [boolean, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            int intValue = num.intValue();
            Bitmap bitmap3 = bitmap;
            Intrinsics.checkNotNullParameter(bitmap3, "oldValue");
            if (z) {
                l62 l62 = l62.this;
                hzb.a(l62.l, new k62(l62, intValue, bitmap3));
            }
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public final class b extends LruCache<Integer, Bitmap> {
        public b(int i) {
            super(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [boolean, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            Block block;
            int intValue = num.intValue();
            Bitmap bitmap3 = bitmap;
            Intrinsics.checkNotNullParameter(bitmap3, "oldValue");
            if (z) {
                l62 l62 = l62.this;
                synchronized (l62.h) {
                    if (l62.i.contains(Integer.valueOf(intValue)) && (block = l62.h().getBlock(intValue)) != null && l62.n(l62.i(), block, intValue, bitmap3)) {
                        ((BlockCache.BlockCacheInfo) l62.o.getValue()).addBlock(block.getDateKey(), intValue, block);
                        kg8.e("BlockCacheService", "entryRemoved.saveBitmapToDisk, type: " + l62.i() + ", blockKey: " + intValue, null);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class c {
        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r4v0 long), (r6v0 int)] */
        @JvmStatic
        public static long a(long j, long j2, int i, String str) {
            boolean z;
            int i2;
            long j3;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                j3 = j << 32;
                StringBuilder sb = new StringBuilder();
                sb.append(j2);
                sb.append(i);
                i2 = sb.toString().hashCode();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(j2);
                sb2.append(i);
                j3 = (j << 32) + ((long) sb2.toString().hashCode());
                i2 = str.hashCode();
            }
            return j3 + ((long) i2);
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<BlockCache.BlockCacheInfo> {
        final /* synthetic */ l62 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(l62 l62) {
            super(0);
            this.this$0 = l62;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlockCache.BlockCacheInfo invoke() {
            this.this$0.k();
            BlockCache.a aVar = BlockCache.c;
            l62 l62 = this.this$0;
            Context context = l62.f6638a;
            int i = l62.i().f5768a;
            aVar.getClass();
            BlockCache.BlockCacheInfo b = BlockCache.a.b(i, context);
            this.this$0.m.getAndSet(true);
            return b;
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $newSize;
        final /* synthetic */ int $oldSize;
        final /* synthetic */ j62.a $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(j62.a aVar, int i, int i2) {
            super(0);
            this.$type = aVar;
            this.$oldSize = i;
            this.$newSize = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "BitmapFromDiskCache, enlarge buffer. cacheType:" + this.$type + " oldSize:" + this.$oldSize + " newSize:" + this.$newSize;
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Block $block;
        final /* synthetic */ int $blockKey;
        final /* synthetic */ tt7 $file;
        final /* synthetic */ boolean $success;
        final /* synthetic */ j62.a $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(j62.a aVar, int i, boolean z, tt7 tt7, Block block) {
            super(0);
            this.$type = aVar;
            this.$blockKey = i;
            this.$success = z;
            this.$file = tt7;
            this.$block = block;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBitmapFromDiskCache, read bitmap wrong, layoutType: " + this.$type + ", blockKey: " + this.$blockKey + ", delete success: " + this.$success + ", file: " + this.$file + ", " + this.$block;
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockKey;
        final /* synthetic */ abb $cacheKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, abb abb) {
            super(0);
            this.$blockKey = i;
            this.$cacheKey = abb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBlockData remove the block, blockKey: " + this.$blockKey + ", cacheKey: " + this.$cacheKey;
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockKey;
        final /* synthetic */ abb $cacheKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, abb abb) {
            super(0);
            this.$blockKey = i;
            this.$cacheKey = abb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBlockData block is null, blockKey: " + this.$blockKey + ", cacheKey: " + this.$cacheKey;
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Block $block;
        final /* synthetic */ int $blockKey;
        final /* synthetic */ Map<Long, Item> $itemsMap;
        final /* synthetic */ l62 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(l62 l62, int i, Map<Long, Item> map, Block block) {
            super(0);
            this.this$0 = l62;
            this.$blockKey = i;
            this.$itemsMap = map;
            this.$block = block;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("isBlockFull, type: ");
            sb.append(this.this$0.i());
            sb.append(", blockKey: ");
            sb.append(this.$blockKey);
            sb.append(", itemsMap.size: ");
            q62.b(this.$itemsMap, sb, ", ");
            sb.append(this.$block);
            return sb.toString();
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<BlockCache.BlockCacheInfo> {
        final /* synthetic */ l62 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(l62 l62) {
            super(0);
            this.this$0 = l62;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlockCache.BlockCacheInfo invoke() {
            this.this$0.k();
            BlockCache.a aVar = BlockCache.c;
            l62 l62 = this.this$0;
            Context context = l62.f6638a;
            int i = l62.i().f5768a;
            aVar.getClass();
            return BlockCache.a.b(i, context);
        }
    }

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap $blockBitmap;
        final /* synthetic */ Ref.BooleanRef $isUpdatedSuccessful;
        final /* synthetic */ int $itemIndex;
        final /* synthetic */ Bitmap $itemThumb;
        final /* synthetic */ l62 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Bitmap bitmap, Ref.BooleanRef booleanRef, l62 l62, int i, Bitmap bitmap2) {
            super(0);
            this.$blockBitmap = bitmap;
            this.$isUpdatedSuccessful = booleanRef;
            this.this$0 = l62;
            this.$itemIndex = i;
            this.$itemThumb = bitmap2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.$blockBitmap.isRecycled() || !this.$blockBitmap.isMutable()) {
                kg8.K("BlockCacheService", "updateItemBitmap, isRecycled =" + this.$blockBitmap.isRecycled() + " isMutable=" + this.$blockBitmap.isMutable(), null);
                this.$isUpdatedSuccessful.element = false;
                return;
            }
            this.this$0.j.setBitmap(this.$blockBitmap);
            int i = (this.$itemIndex % this.this$0.i().f) * this.this$0.i().b;
            int i2 = (this.$itemIndex / this.this$0.i().f) * this.this$0.i().c;
            Rect rect = new Rect(i, i2, this.this$0.i().b + i, this.this$0.i().c + i2);
            l62 l62 = this.this$0;
            l62.j.drawRect(rect, l62.k);
            this.this$0.j.drawBitmap(this.$itemThumb, (Rect) null, rect, (Paint) null);
        }
    }

    public l62(Context context, j62.a aVar, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        this.f6638a = context;
        this.b = aVar;
        this.c = i2;
        this.d = i3;
        this.f = context.getColor(R$color.base_timeline_background_color);
        this.g = new a(i3);
        this.h = new b(i4);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.k = paint;
    }

    public final LinkedHashMap a(Bitmap bitmap, Map map) {
        int i2;
        int i3;
        Iterator it;
        Triple triple;
        Triple triple2;
        int i4;
        int i5 = 2;
        int i6 = i().b / 2;
        int i7 = i().c / 2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            long longValue = ((Number) entry.getKey()).longValue();
            Item item = (Item) entry.getValue();
            int indexInBlock = (item.getIndexInBlock() % i().f) * i().b;
            int indexInBlock2 = (item.getIndexInBlock() / i().f) * i().c;
            int i8 = 0;
            int i9 = 0;
            while (i8 < i5) {
                int i10 = 0;
                while (true) {
                    if (i10 >= i5) {
                        i2 = i6;
                        i3 = i7;
                        it = it2;
                        break;
                    }
                    int i11 = item.getPixels()[i9];
                    int pixel = bitmap.getPixel((i6 * i10) + (i6 / 2) + indexInBlock, (i7 * i8) + (i7 / 2) + indexInBlock2);
                    Bitmap.Config f2 = a42.f(bitmap);
                    i2 = i6;
                    if (f2 == Bitmap.Config.RGB_565) {
                        i3 = i7;
                        triple = new Triple(Integer.valueOf((i11 >> 11) & 31), Integer.valueOf((i11 >> 5) & 63), Integer.valueOf(i11 & 31));
                    } else {
                        i3 = i7;
                        triple = new Triple(Integer.valueOf((i11 >> 16) & 255), Integer.valueOf((i11 >> 8) & 255), Integer.valueOf(i11 & 255));
                    }
                    int intValue = ((Number) triple.component1()).intValue();
                    int intValue2 = ((Number) triple.component2()).intValue();
                    int intValue3 = ((Number) triple.component3()).intValue();
                    if (f2 == Bitmap.Config.RGB_565) {
                        it = it2;
                        triple2 = new Triple(Integer.valueOf((pixel >> 11) & 31), Integer.valueOf((pixel >> 5) & 63), Integer.valueOf(pixel & 31));
                    } else {
                        it = it2;
                        triple2 = new Triple(Integer.valueOf((pixel >> 16) & 255), Integer.valueOf((pixel >> 8) & 255), Integer.valueOf(pixel & 255));
                    }
                    int intValue4 = ((Number) triple2.component1()).intValue();
                    int intValue5 = ((Number) triple2.component2()).intValue();
                    int intValue6 = ((Number) triple2.component3()).intValue();
                    int abs = Math.abs(intValue - intValue4);
                    boolean z = true;
                    if (abs <= 50) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    if (Math.abs(intValue2 - intValue5) <= 50) {
                        i4++;
                    }
                    if (Math.abs(intValue3 - intValue6) <= 50) {
                        i4++;
                    }
                    i5 = 2;
                    if (i4 < 2) {
                        z = false;
                    }
                    if (!z) {
                        linkedHashMap.put(Long.valueOf(longValue), item);
                        break;
                    }
                    i9++;
                    i10++;
                    i6 = i2;
                    it2 = it;
                    i7 = i3;
                }
                i8++;
                i6 = i2;
                it2 = it;
                i7 = i3;
            }
        }
        return linkedHashMap;
    }

    public final Bitmap b(boolean z) {
        Bitmap bitmap;
        r4a r4a = this.q;
        if (r4a != null) {
            bitmap = r4a.c(c(z));
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(i().b * i().f, i().c * i().g, c(z));
            Intrinsics.checkNotNull(bitmap);
            bitmap.eraseColor(this.f);
            Unit unit = Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(bitmap);
        return bitmap;
    }

    public Bitmap.Config c(boolean z) {
        return this.e;
    }

    public final Bitmap d(j62.a aVar, int i2, Block block, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "type");
        Intrinsics.checkNotNullParameter(block, "block");
        Integer valueOf = Integer.valueOf(i2);
        a aVar2 = this.g;
        Bitmap bitmap = aVar2.get(valueOf);
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap e2 = e(aVar, i2, block, z);
        if (e2 == null) {
            return null;
        }
        aVar2.put(Integer.valueOf(i2), e2);
        return e2;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable, android.graphics.Bitmap] */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ed, code lost:
        if (r(r17, r5, r4) != false) goto L_0x00ef;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap e(com.oplus.aiunit.vision.j62.a r16, int r17, com.oplus.gallery.foundation.cache.diskcache.Block r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 299
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l62.e(com.oplus.aiunit.vision.j62$a, int, com.oplus.gallery.foundation.cache.diskcache.Block, boolean):android.graphics.Bitmap");
    }

    public synchronized BlockCache f(abb abb) {
        int i2;
        Intrinsics.checkNotNullParameter(abb, "cacheKey");
        int i3 = abb.b;
        int i4 = abb.d;
        if (i4 == 0) {
            i2 = 0;
        } else {
            i2 = (int) Math.log10((double) i4);
        }
        int pow = (int) ((Math.pow(10.0d, (double) (i2 + 1)) * ((double) i3)) + ((double) i4));
        Block block = h().getBlock(abb.b, pow);
        if (block == null) {
            kg8.H("BlockCacheService", 5, new h(pow, abb));
            return null;
        } else if (block.getItemList().get(Long.valueOf(abb.c)) == null) {
            if (rfm.f9454a) {
                kg8.K("BlockCacheService", "getBlockData block item not in list, cacheKey: " + abb + ", " + block, null);
            }
            return null;
        } else {
            Bitmap d2 = d(i(), pow, block, true);
            if (d2 != null) {
                return new BlockCache(block, d2);
            }
            h().removeBlock(abb.b, pow);
            kg8.H("BlockCacheService", 5, new g(pow, abb));
            return null;
        }
    }

    public final tt7 g(j62.a aVar, int i2, boolean z) {
        String str;
        long c2 = xw4.c(String.valueOf(i2));
        BlockCache.a aVar2 = BlockCache.c;
        int i3 = aVar.f5768a;
        j();
        aVar2.getClass();
        Context context = this.f6638a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(".bin", "suffix");
        String c3 = BlockCache.a.c(context);
        if (c3 != null) {
            StringBuilder a2 = wdo.a(c3);
            a2.append("data_" + i3 + '_');
            a2.append(Math.abs(c2));
            a2.append(".bin");
            str = a2.toString();
        } else {
            str = null;
        }
        if (str != null) {
            return new tt7(str);
        }
        return null;
    }

    public final BlockCache.BlockCacheInfo h() {
        return (BlockCache.BlockCacheInfo) this.n.getValue();
    }

    public j62.a i() {
        return this.b;
    }

    public final void k() {
        BlockCache.c.getClass();
        String c2 = BlockCache.a.c(this.f6638a);
        if (c2 != null) {
            tt7 tt7 = new tt7(c2);
            if (!tt7.e()) {
                tt7.x();
            } else if (!tt7.p()) {
                tt7.d();
                tt7.x();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0085 A[Catch: all -> 0x01fc, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x001a, B:7:0x0020, B:9:0x003a, B:11:0x0040, B:12:0x0060, B:14:0x0077, B:16:0x0085, B:17:0x008b, B:18:0x0098, B:20:0x009e, B:25:0x00b7, B:26:0x00bf, B:27:0x00c2, B:29:0x00cc, B:31:0x00d2, B:33:0x0106, B:35:0x010a, B:37:0x013f, B:39:0x0149, B:41:0x015c, B:43:0x018e, B:44:0x01c4, B:46:0x01ca), top: B:53:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x008b A[Catch: all -> 0x01fc, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x001a, B:7:0x0020, B:9:0x003a, B:11:0x0040, B:12:0x0060, B:14:0x0077, B:16:0x0085, B:17:0x008b, B:18:0x0098, B:20:0x009e, B:25:0x00b7, B:26:0x00bf, B:27:0x00c2, B:29:0x00cc, B:31:0x00d2, B:33:0x0106, B:35:0x010a, B:37:0x013f, B:39:0x0149, B:41:0x015c, B:43:0x018e, B:44:0x01c4, B:46:0x01ca), top: B:53:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x010a A[Catch: all -> 0x01fc, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x001a, B:7:0x0020, B:9:0x003a, B:11:0x0040, B:12:0x0060, B:14:0x0077, B:16:0x0085, B:17:0x008b, B:18:0x0098, B:20:0x009e, B:25:0x00b7, B:26:0x00bf, B:27:0x00c2, B:29:0x00cc, B:31:0x00d2, B:33:0x0106, B:35:0x010a, B:37:0x013f, B:39:0x0149, B:41:0x015c, B:43:0x018e, B:44:0x01c4, B:46:0x01ca), top: B:53:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x013f A[Catch: all -> 0x01fc, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x001a, B:7:0x0020, B:9:0x003a, B:11:0x0040, B:12:0x0060, B:14:0x0077, B:16:0x0085, B:17:0x008b, B:18:0x0098, B:20:0x009e, B:25:0x00b7, B:26:0x00bf, B:27:0x00c2, B:29:0x00cc, B:31:0x00d2, B:33:0x0106, B:35:0x010a, B:37:0x013f, B:39:0x0149, B:41:0x015c, B:43:0x018e, B:44:0x01c4, B:46:0x01ca), top: B:53:0x0001 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.oplus.gallery.foundation.cache.diskcache.BlockCache l(com.oplus.aiunit.vision.abb r12, android.graphics.Bitmap r13, java.util.Map<java.lang.Long, com.oplus.gallery.foundation.cache.diskcache.Item> r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 511
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l62.l(com.oplus.aiunit.vision.abb, android.graphics.Bitmap, java.util.Map, boolean):com.oplus.gallery.foundation.cache.diskcache.BlockCache");
    }

    public final void m(int i2, Block block, Bitmap bitmap, Map<Long, Item> map) {
        boolean z;
        this.g.put(Integer.valueOf(i2), bitmap);
        this.p = i2;
        boolean z2 = true;
        if (map == null || map.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z2 = false;
            break;
        }
        for (Number number : map.keySet()) {
            if (!block.getItemList().containsKey(Long.valueOf(number.longValue()))) {
                z2 = false;
                break;
            }
        }
        if (z2) {
            kg8.z("BlockCacheService", null, new i(this, i2, map, block));
            synchronized (this.h) {
                this.i.add(Integer.valueOf(i2));
                this.h.put(Integer.valueOf(i2), bitmap);
            }
        }
    }

    public final boolean n(j62.a aVar, Block block, int i2, Bitmap bitmap) {
        Object obj;
        LinkedHashSet linkedHashSet;
        boolean z;
        boolean z2 = false;
        if (!aVar.h) {
            return false;
        }
        tt7 g2 = g(aVar, i2, block.isSupportLossLess());
        if (g2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                linkedHashSet = this.i;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (!linkedHashSet.contains(Integer.valueOf(i2))) {
                return false;
            }
            g2.b();
            kg8.e("BlockCacheService", "saveBitmapToDisk.run file: " + g2, null);
            FileOutputStream fileOutputStream = new FileOutputStream(g2.b);
            byte[] d2 = w52.d(bitmap, aVar.a(block.isSupportLossLess()), aVar.b(block.isSupportLossLess()));
            if (d2 != null) {
                if (d2.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    BlockCache.c.getClass();
                    BlockCache.a.a((i2 % 255) + 255, d2);
                    int length = d2.length;
                    byte[] bArr = {(byte) ((length >> 24) & 255), (byte) ((length >> 16) & 255), (byte) ((length >> 8) & 255), (byte) (length & 255)};
                    long d3 = xw4.d(bArr);
                    ByteBuffer allocate = ByteBuffer.allocate(8);
                    allocate.putLong(0, d3);
                    byte[] array = allocate.array();
                    fileOutputStream.write(bArr);
                    fileOutputStream.write(d2);
                    fileOutputStream.write(array);
                    linkedHashSet.remove(Integer.valueOf(i2));
                    z2 = true;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            if (!z2) {
                kg8.e("BlockCacheService", "saveBitmapToDisk.run save failed, remove file. deleted: " + g2.d(), null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                kg8.o("BlockCacheService", "saveBitmapToDisk, error: ", r11);
                g2.d();
                k();
            }
        }
        return z2;
    }

    public final void o(Bitmap bitmap, Item item, int i2, int i3) {
        if (rfm.c && i().h) {
            int indexInBlock = item.getIndexInBlock();
            int i4 = (indexInBlock % i().f) * i().b;
            int i5 = (indexInBlock / i().f) * i().c;
            int i6 = i2 / 2;
            int i7 = i3 / 2;
            int i8 = 0;
            for (int i9 = 0; i9 < 2; i9++) {
                for (int i10 = 0; i10 < 2; i10++) {
                    item.getPixels()[i8] = bitmap.getPixel((i6 * i10) + (i6 / 2) + i4, (i7 * i9) + (i7 / 2) + i5);
                    i8++;
                }
            }
        }
    }

    public final void p(boolean z) {
        int i2;
        int i3 = this.c;
        int i4 = this.d;
        if (z) {
            i2 = i3;
        } else {
            i2 = i4;
        }
        StringBuilder sb = new StringBuilder("isForeground:");
        sb.append(z);
        sb.append(", foregroundCacheSize:");
        sb.append(i3);
        sb.append(", backgroundCacheSize:");
        u61.b(sb, i4, ", targetSize:", i2, ", bitmapBlockCache {size:");
        a aVar = this.g;
        sb.append(aVar.size());
        sb.append(", maxSize:");
        sb.append(aVar.maxSize());
        sb.append('}');
        kg8.e("BlockCacheService", sb.toString(), null);
        aVar.resize(i2);
    }

    public final boolean q(Bitmap bitmap, Bitmap bitmap2, int i2, int i3) {
        if (i2 < 0 || i2 > i().j - 1) {
            kg8.K("BlockCacheService", cfi.a("updateItemBitmap, itemIndex=", i2, " is out of bound, blockKey=", i3), null);
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        hzb.a(this.l, new k(bitmap, booleanRef, this, i2, bitmap2));
        return booleanRef.element;
    }

    public final boolean r(int i2, Block block, Bitmap bitmap) {
        Object obj;
        if (!(rfm.c && i().h)) {
            return true;
        }
        boolean z = false;
        try {
            Result.Companion companion = Result.Companion;
            LinkedHashMap a2 = a(bitmap, block.getItemList());
            z = a2.isEmpty();
            if (!z) {
                kg8.e("BlockCacheService", "verifyItemPixelMatches, blockKey:" + i2 + ", size:" + a2.size(), null);
                for (Number number : a2.keySet()) {
                    block.removeItem(number.longValue());
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.o("BlockCacheService", "verifyItemPixelMatches, blockKey:" + i2 + ", fail: ", r5);
        }
        return z;
    }

    public void j() {
    }
}
