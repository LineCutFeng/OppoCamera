package androidx.graphics.lowlatency;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ParamQueue.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0013\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0014\u001a\u00020\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0016H\bø\u0001\u0000J\u0006\u0010\u0017\u001a\u00020\u0018J \u0010\u0019\u001a\u00020\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0016H\bø\u0001\u0000J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\nX\u000e¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001c"}, d2 = {"Landroidx/graphics/lowlatency/ParamQueue;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "mIndex", "", "mLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mParams", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "add", "", "param", "(Ljava/lang/Object;)V", "addAll", "params", "", IndexProtocol.METHOD_CLEAR, GalleryOpenProvider.COLUMN_COUNT, "flush", "block", "Lkotlin/Function1;", "isEmpty", "", "next", "release", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParamQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParamQueue.kt\nandroidx/graphics/lowlatency/ParamQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
/* loaded from: classes.dex */
public final class ParamQueue<T> {
    private int mIndex;
    private final ReentrantLock mLock = new ReentrantLock();
    private ArrayList<T> mParams = new ArrayList<>();

    public final void add(T t) {
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            this.mParams.add(t);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void addAll(Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "params");
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            this.mParams.addAll(collection);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void clear() {
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            this.mIndex = 0;
            this.mParams.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int count() {
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            return this.mParams.size();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void flush(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        while (true) {
            try {
                if (this.mIndex < this.mParams.size()) {
                    ArrayList arrayList = this.mParams;
                    int i = this.mIndex;
                    this.mIndex = i + 1;
                    function1.invoke((Object) arrayList.get(i));
                } else {
                    Unit unit = Unit.INSTANCE;
                    return;
                }
            } finally {
                InlineMarker.finallyStart(1);
                reentrantLock.unlock();
                InlineMarker.finallyEnd(1);
            }
        }
    }

    public final boolean isEmpty() {
        if (count() == 0) {
            return true;
        }
        return false;
    }

    public final void next(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            if (this.mIndex < this.mParams.size()) {
                ArrayList arrayList = this.mParams;
                int i = this.mIndex;
                this.mIndex = i + 1;
                function1.invoke((Object) arrayList.get(i));
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(1);
            reentrantLock.unlock();
            InlineMarker.finallyEnd(1);
        }
    }

    public final Collection<T> release() {
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            ArrayList<T> arrayList = this.mParams;
            this.mParams = new ArrayList<>();
            this.mIndex = 0;
            return arrayList;
        } finally {
            reentrantLock.unlock();
        }
    }
}
