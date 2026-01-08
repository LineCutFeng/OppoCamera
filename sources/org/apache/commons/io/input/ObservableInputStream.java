package org.apache.commons.io.input;

import com.oplus.aiunit.vision.psd;
import com.oplus.aiunit.vision.yw7;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.input.ObservableInputStream;

/* loaded from: classes3.dex */
public class ObservableInputStream extends ProxyInputStream {
    private final List<Observer> observers;

    /* loaded from: classes3.dex */
    public static abstract class Observer {
        public void data(int i) {
        }

        public void data(byte[] bArr, int i, int i2) {
        }

        public void closed() {
        }

        public void finished() {
        }

        public void error(IOException iOException) {
            throw iOException;
        }
    }

    public ObservableInputStream(InputStream inputStream) {
        this(inputStream, new ArrayList());
    }

    private void forEachObserver(IOConsumer<Observer> iOConsumer) {
        IOConsumer.forAll(iOConsumer, this.observers);
    }

    private void notify(byte[] bArr, int i, int i2, IOException iOException) {
        if (iOException != null) {
            noteError(iOException);
            throw iOException;
        } else if (i2 == -1) {
            noteFinished();
        } else if (i2 > 0) {
            noteDataBytes(bArr, i, i2);
        }
    }

    public void add(Observer observer) {
        this.observers.add(observer);
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public void close() {
        IOException e;
        try {
            super.close();
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        if (e == null) {
            noteClosed();
        } else {
            noteError(e);
        }
    }

    public void consume() {
        IOUtils.consume(this);
    }

    public List<Observer> getObservers() {
        return new ArrayList(this.observers);
    }

    public void noteClosed() {
        forEachObserver(new yw7(2));
    }

    public void noteDataByte(int i) {
        forEachObserver(new IOConsumer(i) { // from class: com.oplus.aiunit.vision.qsd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f9149a;

            {
                this.f9149a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).data(this.f9149a);
            }
        });
    }

    public void noteDataBytes(byte[] bArr, int i, int i2) {
        forEachObserver(new IOConsumer(bArr, i, i2) { // from class: com.oplus.aiunit.vision.rsd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ byte[] f9602a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f9602a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).data(this.f9602a, this.b, this.c);
            }
        });
    }

    public void noteError(IOException iOException) {
        forEachObserver(new IOConsumer(iOException) { // from class: com.oplus.aiunit.vision.osd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ IOException f8205a;

            {
                this.f8205a = r1;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).error(this.f8205a);
            }
        });
    }

    public void noteFinished() {
        forEachObserver(new psd());
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        IOException e;
        int i;
        try {
            i = super.read();
            e = null;
        } catch (IOException e2) {
            e = e2;
            i = 0;
        }
        if (e == null) {
            if (i == -1) {
                noteFinished();
            } else {
                noteDataByte(i);
            }
            return i;
        }
        noteError(e);
        throw e;
    }

    public void remove(Observer observer) {
        this.observers.remove(observer);
    }

    public void removeAllObservers() {
        this.observers.clear();
    }

    private ObservableInputStream(InputStream inputStream, List<Observer> list) {
        super(inputStream);
        this.observers = list;
    }

    public ObservableInputStream(InputStream inputStream, Observer... observerArr) {
        this(inputStream, Arrays.asList(observerArr));
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        IOException e;
        int i;
        try {
            i = super.read(bArr);
            e = null;
        } catch (IOException e2) {
            e = e2;
            i = 0;
        }
        notify(bArr, 0, i, e);
        return i;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        IOException e;
        try {
            i3 = super.read(bArr, i, i2);
            e = null;
        } catch (IOException e2) {
            e = e2;
            i3 = 0;
        }
        notify(bArr, i, i3, e);
        return i3;
    }
}
