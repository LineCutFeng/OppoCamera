package org.apache.commons.io.output;

import com.oplus.aiunit.vision.pqj;
import com.oplus.aiunit.vision.ry7;
import com.oplus.aiunit.vision.ty7;
import java.io.Writer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.output.FilterCollectionWriter;

/* loaded from: classes3.dex */
public class FilterCollectionWriter extends Writer {
    protected final Collection<Writer> EMPTY_WRITERS;
    protected final Collection<Writer> writers;

    public FilterCollectionWriter(Collection<Writer> collection) {
        List emptyList = Collections.emptyList();
        this.EMPTY_WRITERS = emptyList;
        this.writers = collection == null ? emptyList : collection;
    }

    private FilterCollectionWriter forAllWriters(IOConsumer<Writer> iOConsumer) {
        IOConsumer.forAll(iOConsumer, writers());
        return this;
    }

    private Stream<Writer> writers() {
        return this.writers.stream().filter(new pqj(2));
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        forAllWriters(new ry7());
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        forAllWriters(new ty7());
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        forAllWriters(new IOConsumer(cArr) { // from class: com.oplus.aiunit.vision.sy7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ char[] f10134a;

            {
                this.f10134a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.c(this.f10134a, (Writer) obj);
            }
        });
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        forAllWriters(new IOConsumer(cArr, i, i2) { // from class: com.oplus.aiunit.vision.uy7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ char[] f11028a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f11028a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.n(this.f11028a, this.b, this.c, (Writer) obj);
            }
        });
    }

    @Override // java.io.Writer
    public void write(int i) {
        forAllWriters(new IOConsumer(i) { // from class: com.oplus.aiunit.vision.py7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f8741a;

            {
                this.f8741a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.Q(this.f8741a, (Writer) obj);
            }
        });
    }

    public FilterCollectionWriter(Writer... writerArr) {
        List emptyList = Collections.emptyList();
        this.EMPTY_WRITERS = emptyList;
        this.writers = writerArr != null ? Arrays.asList(writerArr) : emptyList;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) {
        return forAllWriters(new IOConsumer(c) { // from class: com.oplus.aiunit.vision.ny7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ char f7834a;

            {
                this.f7834a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.k(this.f7834a, (Writer) obj);
            }
        });
    }

    @Override // java.io.Writer
    public void write(String str) {
        forAllWriters(new IOConsumer(str) { // from class: com.oplus.aiunit.vision.my7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f7379a;

            {
                this.f7379a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.m(this.f7379a, (Writer) obj);
            }
        });
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        return forAllWriters(new IOConsumer(charSequence) { // from class: com.oplus.aiunit.vision.qy7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CharSequence f9211a;

            {
                this.f9211a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.s(this.f9211a, (Writer) obj);
            }
        });
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        forAllWriters(new IOConsumer(str, i, i2) { // from class: com.oplus.aiunit.vision.vy7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f11473a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f11473a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.X(this.f11473a, this.b, this.c, (Writer) obj);
            }
        });
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) {
        return forAllWriters(new IOConsumer(charSequence, i, i2) { // from class: com.oplus.aiunit.vision.oy7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CharSequence f8272a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f8272a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                FilterCollectionWriter.a(this.f8272a, this.b, this.c, (Writer) obj);
            }
        });
    }
}
