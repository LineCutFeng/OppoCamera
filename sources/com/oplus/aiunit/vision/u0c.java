package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: Flags.kt */
@SourceDebugExtension({"SMAP\nFlags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Flags.kt\ncom/oplus/gallery/foundation/util/datastructure/LongFlags\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,192:1\n13337#2,2:193\n13337#2,2:195\n*S KotlinDebug\n*F\n+ 1 Flags.kt\ncom/oplus/gallery/foundation/util/datastructure/LongFlags\n*L\n114#1:193,2\n123#1:195,2\n*E\n"})
/* loaded from: classes9.dex */
public final class u0c implements Iterable<Long>, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public long f10602a;

    /* compiled from: Flags.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Iterator<Long>, KMappedMarker {

        /* renamed from: a  reason: collision with root package name */
        public final long f10603a;
        public int b;

        public a(long j) {
            this.f10603a = j;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b < 64) {
                return true;
            }
            return false;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final Long next() {
            if (hasNext()) {
                int i = this.b;
                this.b = i + 1;
                return Long.valueOf((1 << i) & this.f10603a);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ u0c(int i) {
        this(0L);
    }

    public final void b(long... jArr) {
        Intrinsics.checkNotNullParameter(jArr, Downloads.Impl.COLUMN_FLAGS);
        for (long j : jArr) {
            this.f10602a = j | this.f10602a;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Long> iterator() {
        return new a(this.f10602a);
    }

    public u0c(long j) {
        this.f10602a = j;
    }
}
