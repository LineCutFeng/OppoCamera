package com.oplus.gallery.foundation.cache.diskcache;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.tt7;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlockCache.kt */
/* loaded from: classes9.dex */
public final class BlockCache {
    public static final a c = new a();

    /* renamed from: a  reason: collision with root package name */
    public final Block f13958a;
    public final WeakReference<Bitmap> b;

    /* compiled from: BlockCache.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static void a(int i, byte[] bArr) {
            boolean z;
            Intrinsics.checkNotNullParameter(bArr, "data");
            if (bArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if ((!z) && bArr.length >= i) {
                for (int i2 = 0; i2 < i; i2++) {
                    bArr[i2] = (byte) (((byte) (~bArr[i2])) & -1);
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:43:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x00d9  */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.oplus.gallery.foundation.cache.diskcache.BlockCache.BlockCacheInfo b(int r12, android.content.Context r13) {
            /*
            // Method dump skipped, instructions count: 399
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.cache.diskcache.BlockCache.a.b(int, android.content.Context):com.oplus.gallery.foundation.cache.diskcache.BlockCache$BlockCacheInfo");
        }

        @JvmStatic
        public static String c(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            File externalCacheDir = context.getExternalCacheDir();
            String str2 = null;
            if (externalCacheDir != null) {
                str = externalCacheDir.getAbsolutePath();
            } else {
                str = null;
            }
            if (str == null) {
                kg8.K("BlockCache", "getCacheDirPath fail externalCacheDir is null", null);
                return null;
            }
            StringBuilder sb = new StringBuilder();
            File externalCacheDir2 = context.getExternalCacheDir();
            if (externalCacheDir2 != null) {
                str2 = externalCacheDir2.getAbsolutePath();
            }
            sb.append(str2);
            String str3 = tt7.c;
            return o58.a(sb, str3, "timeline", str3);
        }

        public static String d(int i, Context context) {
            String c = c(context);
            if (c == null) {
                return null;
            }
            return c + "cacheinfo" + i;
        }

        @JvmStatic
        public static void e(Context context, BlockCacheInfo blockCacheInfo, int i) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(blockCacheInfo, "cacheInfo");
            String d = d(i, context);
            if (d != null) {
                a aVar = BlockCache.c;
                try {
                    Result.Companion companion = Result.Companion;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(blockCacheInfo);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectOutputStream, null);
                    tt7 tt7 = new tt7(d);
                    if (!tt7.e()) {
                        boolean b = tt7.b();
                        kg8.e("BlockCache", "saveBlockCacheInfo  file.createNewFile success:" + b, null);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    int length = byteArrayOutputStream.toByteArray().length;
                    aVar.getClass();
                    a(length, byteArray);
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    FileOutputStream fileOutputStream = new FileOutputStream(tt7.b);
                    fileOutputStream.write(byteArray);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj);
                if (r5 != null) {
                    kg8.o("BlockCache", "saveBlockCacheInfo  error: ", r5);
                }
            }
        }
    }

    public BlockCache(Block block, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f13958a = block;
        this.b = new WeakReference<>(bitmap);
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder("BlockCache(");
        sb.append(this.f13958a);
        sb.append(", bmp:");
        Bitmap bitmap = this.b.get();
        if (bitmap != null) {
            i = bitmap.hashCode();
        } else {
            i = 0;
        }
        return kj1.a(sb, i, ')');
    }

    /* compiled from: BlockCache.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bJ$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00100\u000fJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R,\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00190\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/oplus/gallery/foundation/cache/diskcache/BlockCache$BlockCacheInfo;", "Ljava/io/Serializable;", "", "dateKey", "blockKey", "Lcom/oplus/gallery/foundation/cache/diskcache/Block;", "block", "", "addBlock", "removeBlock", "getBlock", "", "itemKey", "removeItem", "Lkotlin/Pair;", "", "", "getAllBlockInfo", "Ljava/io/PrintWriter;", "writer", "dump", "version", "I", "getVersion", "()I", "", "blockMap", "Ljava/util/Map;", "<init>", "(I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libcache_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nBlockCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockCache.kt\ncom/oplus/gallery/foundation/cache/diskcache/BlockCache$BlockCacheInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,248:1\n1855#2,2:249\n1855#2:251\n1855#2,2:252\n1856#2:254\n1855#2,2:259\n215#3,2:255\n215#3:257\n215#3:258\n216#3:261\n216#3:262\n*S KotlinDebug\n*F\n+ 1 BlockCache.kt\ncom/oplus/gallery/foundation/cache/diskcache/BlockCache$BlockCacheInfo\n*L\n65#1:249,2\n79#1:251\n80#1:252,2\n79#1:254\n105#1:259,2\n90#1:255,2\n101#1:257\n103#1:258\n103#1:261\n101#1:262\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class BlockCacheInfo implements Serializable {
        public static final a Companion = new a();
        private static final String TAG = "BlockCache.BlockCacheInfo";
        private final Map<Integer, Map<Integer, Block>> blockMap = new LinkedHashMap();
        private final int version;

        /* compiled from: BlockCache.kt */
        /* loaded from: classes9.dex */
        public static final class a {
        }

        public BlockCacheInfo(int i) {
            this.version = i;
        }

        public final void addBlock(int i, int i2, Block block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Map<Integer, Block> map = this.blockMap.get(Integer.valueOf(i));
            if (map == null) {
                map = new LinkedHashMap<>();
            }
            map.put(Integer.valueOf(i2), block);
            this.blockMap.put(Integer.valueOf(i), map);
        }

        public final void dump(PrintWriter printWriter) {
            Intrinsics.checkNotNullParameter(printWriter, "writer");
            printWriter.println("dump cache info version=" + this.version);
            printWriter.println("dump nodeMap size=" + this.blockMap.size());
            for (Map.Entry<Integer, Map<Integer, Block>> entry : this.blockMap.entrySet()) {
                printWriter.println("node dateKey=" + entry.getKey().intValue() + ", blocksMapSize=" + entry.getValue().size());
                for (Map.Entry<Integer, Block> entry2 : entry.getValue().entrySet()) {
                    int intValue = entry2.getKey().intValue();
                    Block value = entry2.getValue();
                    printWriter.println("blockMap blockKey=" + intValue + ", " + value);
                    for (Number number : value.getItemList().keySet()) {
                        long longValue = number.longValue();
                        StringBuilder a2 = gq.a("block itemKey=", longValue, ", ");
                        a2.append(value.getItemList().get(Long.valueOf(longValue)));
                        printWriter.println(a2.toString());
                    }
                }
            }
        }

        public final Collection<Map<Integer, Block>> getAllBlockInfo() {
            return this.blockMap.values();
        }

        public final Block getBlock(int i) {
            Iterator<T> it = this.blockMap.values().iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (map.containsKey(Integer.valueOf(i))) {
                    return (Block) map.get(Integer.valueOf(i));
                }
            }
            return null;
        }

        public final int getVersion() {
            return this.version;
        }

        public final void removeBlock(int i, int i2) {
            Map<Integer, Block> map = this.blockMap.get(Integer.valueOf(i));
            if (map != null && map.containsKey(Integer.valueOf(i2))) {
                map.remove(Integer.valueOf(i2));
            }
        }

        public final void removeItem(long j) {
            Iterator<T> it = this.blockMap.values().iterator();
            while (it.hasNext()) {
                for (Block block : ((Map) it.next()).values()) {
                    if (block.getItemList().containsKey(Long.valueOf(j))) {
                        block.getItemList().remove(Long.valueOf(j));
                        return;
                    }
                }
            }
        }

        public final Block getBlock(int i, int i2) {
            Map<Integer, Block> map = this.blockMap.get(Integer.valueOf(i));
            if (map == null || !map.containsKey(Integer.valueOf(i2))) {
                return null;
            }
            return map.get(Integer.valueOf(i2));
        }

        public final Pair<Integer, Block> getBlock(int i, long j) {
            Map<Integer, Block> map = this.blockMap.get(Integer.valueOf(i));
            if (map == null) {
                return null;
            }
            for (Map.Entry<Integer, Block> entry : map.entrySet()) {
                int intValue = entry.getKey().intValue();
                Block value = entry.getValue();
                if (value.getItemList().containsKey(Long.valueOf(j))) {
                    return new Pair<>(Integer.valueOf(intValue), value);
                }
            }
            return null;
        }
    }
}
