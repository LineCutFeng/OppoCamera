package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.collection.LruCache;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.aiunit.vision.l5m;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbnailLoader.kt */
@SourceDebugExtension({"SMAP\nThumbnailLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailLoader.kt\ncom/oplus/support/dmp/aiask/work/ThumbnailLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
/* loaded from: classes8.dex */
public final class u5m {
    public static y1c<String> b;
    public static k5o c;

    /* renamed from: a  reason: collision with root package name */
    public static final u5m f10655a = new u5m();
    public static final b d = new b();

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f10656a;
        public String c;
        public ImageView d;
        public Integer e;
        public Integer f;
        public final int b = -1;
        public int g = -1;
        public int h = -1;
        public int i = -1;

        public a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f10656a = context;
        }

        public final void a(COUIRoundImageView cOUIRoundImageView) {
            String str;
            l5m l5m;
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(cOUIRoundImageView, "imageView");
            this.d = cOUIRoundImageView;
            u5m u5m = u5m.f10655a;
            if (!(cOUIRoundImageView == null || (str = this.c) == null)) {
                StringBuilder a2 = wdo.a(str);
                a2.append(this.g);
                a2.append(this.h);
                a2.append(this.i);
                String sb = a2.toString();
                Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
                Bitmap a3 = u5m.a(sb);
                s5o s5o = null;
                if (a3 != null) {
                    cOUIRoundImageView.setTag(null);
                    cOUIRoundImageView.setImageBitmap(a3);
                    return;
                }
                Integer num = this.e;
                if (num != null) {
                    cOUIRoundImageView.setImageResource(num.intValue());
                }
                if (u5m.c == null) {
                    u5m.c = new k5o("ThumbnailManager", 0, 0, 1, 6);
                }
                k5o k5o = u5m.c;
                if (k5o != null) {
                    Intrinsics.checkNotNullParameter(sb, "workName");
                    ReentrantReadWriteLock reentrantReadWriteLock = k5o.d;
                    ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
                    int i3 = 0;
                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                        i2 = reentrantReadWriteLock.getReadHoldCount();
                    } else {
                        i2 = 0;
                    }
                    for (int i4 = 0; i4 < i2; i4++) {
                        readLock.unlock();
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    LinkedList<s5o> linkedList = k5o.f;
                    try {
                        for (s5o s5o2 : linkedList) {
                            if (Intrinsics.areEqual(s5o2.f9770a, sb)) {
                                s5o = s5o2;
                            }
                        }
                        if (s5o != null) {
                            linkedList.remove(s5o);
                            s5o.a();
                        } else {
                            Unit unit = Unit.INSTANCE;
                            while (i3 < i2) {
                                readLock.lock();
                                i3++;
                            }
                            writeLock.unlock();
                        }
                    } finally {
                        while (i3 < i2) {
                            readLock.lock();
                            i3++;
                        }
                        writeLock.unlock();
                    }
                }
                int i5 = this.g;
                if (i5 != -1) {
                    l5m = new l5m(this.f10656a, this.b, str, this.f, cOUIRoundImageView, i5);
                } else {
                    int i6 = this.h;
                    if (i6 == -1 || (i = this.i) == -1) {
                        l5m = new l5m(this.f10656a, str, this.f, cOUIRoundImageView);
                    } else {
                        l5m = new l5m(this.f10656a, this.b, str, this.f, cOUIRoundImageView, new l5m.b(i6, i));
                    }
                }
                k5o k5o2 = u5m.c;
                if (k5o2 != null) {
                    k5o2.b(sb, l5m, u5m.d);
                }
            }
        }

        public final String toString() {
            String str = this.c;
            ImageView imageView = this.d;
            Integer num = this.e;
            int i = this.g;
            int i2 = this.h;
            int i3 = this.i;
            StringBuilder sb = new StringBuilder("ThumbnailRequest(mRequestId=");
            y8b.a(sb, this.b, ", mUri=", str, ", mView=");
            sb.append(imageView);
            sb.append(", mPlaceHolder=");
            sb.append(num);
            sb.append(", mInSampleSize=");
            u61.b(sb, i, ", mContainerWidth=", i2, ", mContainerHeight=");
            return cic.a(sb, i3, ")");
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b implements icb<l5m.c> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.icb
        public final void a(l5m.c cVar) {
            y1c<String> y1c;
            l5m.c cVar2 = cVar;
            Intrinsics.checkNotNullParameter(cVar2, "product");
            u5m u5m = u5m.f10655a;
            String str = cVar2.b;
            Bitmap bitmap = cVar2.f6632a;
            synchronized (u5m) {
                if (u5m.a(str) == null && (y1c = u5m.b) != null) {
                    y1c.b(str, bitmap);
                }
            }
        }
    }

    public final synchronized Bitmap a(String str) {
        Bitmap bitmap;
        y1c<String> y1c = b;
        bitmap = null;
        if (y1c != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            ReentrantReadWriteLock.ReadLock readLock = y1c.f12358a.readLock();
            readLock.lock();
            LruCache<String, Bitmap> lruCache = y1c.b;
            if (lruCache == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                lruCache = null;
            }
            Bitmap bitmap2 = lruCache.get(str);
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap = bitmap2;
            }
            readLock.unlock();
        }
        return bitmap;
    }
}
