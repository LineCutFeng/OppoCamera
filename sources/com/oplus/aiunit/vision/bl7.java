package com.oplus.aiunit.vision;

import java.io.ByteArrayOutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: ExposedByteArrayOutputStream.kt */
@SourceDebugExtension({"SMAP\nExposedByteArrayOutputStream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedByteArrayOutputStream.kt\ncom/oplus/gallery/standard_lib/util/io/ExposedByteArrayOutputStream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes10.dex */
public final class bl7 extends ByteArrayOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Integer, byte[]> f2419a;
    public final Function1<byte[], Unit> b;

    /* compiled from: ExposedByteArrayOutputStream.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ byte[] $b;
        final /* synthetic */ int $len;
        final /* synthetic */ int $off;
        final /* synthetic */ bl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(byte[] bArr, int i, int i2, bl7 bl7) {
            super(0);
            this.$b = bArr;
            this.$off = i;
            this.$len = i2;
            this.this$0 = bl7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[write] bytes:" + this.$b + Soundex.SILENT_MARKER + this.$b.length + " off:" + this.$off + " len:" + this.$len + " count:" + ((ByteArrayOutputStream) this.this$0).count + " buf:" + ((ByteArrayOutputStream) this.this$0).buf + ' ' + ((ByteArrayOutputStream) this.this$0).buf.length;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bl7(Function1 function1, Function1 function12) {
        super(0);
        Intrinsics.checkNotNullParameter(function1, "getBuffer");
        Intrinsics.checkNotNullParameter(function12, "recycleBuffer");
        this.f2419a = function1;
        this.b = function12;
        ((ByteArrayOutputStream) this).buf = (byte[]) function1.invoke(65536);
    }

    public final void k(int i) {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        if (i - bArr.length > 0) {
            int length = bArr.length << 1;
            if (length - i < 0) {
                length = i;
            }
            if (length - 2147483639 > 0) {
                if (i < 0) {
                    throw new OutOfMemoryError();
                } else if (i > 2147483639) {
                    length = Integer.MAX_VALUE;
                } else {
                    length = 2147483639;
                }
            }
            byte[] invoke = this.f2419a.invoke(Integer.valueOf(length));
            byte[] bArr2 = ((ByteArrayOutputStream) this).buf;
            System.arraycopy(bArr2, 0, invoke, 0, RangesKt.coerceAtMost(bArr2.length, length));
            byte[] bArr3 = ((ByteArrayOutputStream) this).buf;
            Intrinsics.checkNotNullExpressionValue(bArr3, "buf");
            this.b.invoke(bArr3);
            ((ByteArrayOutputStream) this).buf = invoke;
            if (bi8.k()) {
                kg8.c("ExposedBaoStream", 3, new al7(this));
            }
        }
    }

    @Override // java.io.ByteArrayOutputStream
    public final synchronized byte[] toByteArray() {
        byte[] byteArray;
        byteArray = super.toByteArray();
        Function1<byte[], Unit> function1 = this.b;
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        Intrinsics.checkNotNullExpressionValue(bArr, "buf");
        function1.invoke(bArr);
        Intrinsics.checkNotNullExpressionValue(byteArray, "apply(...)");
        return byteArray;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "b");
        if (bi8.k()) {
            kg8.c("ExposedBaoStream", 3, new a(bArr, i, i2, this));
        }
        k(((ByteArrayOutputStream) this).count + i2);
        System.arraycopy(bArr, i, ((ByteArrayOutputStream) this).buf, ((ByteArrayOutputStream) this).count, i2);
        ((ByteArrayOutputStream) this).count += i2;
    }
}
