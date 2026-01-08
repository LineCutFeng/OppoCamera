package org.apache.commons.io.function;

import java.util.stream.BaseStream;
import java.util.stream.Stream;

/* access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class IOStreamAdapter<T> extends IOBaseStreamAdapter<T, IOStream<T>, Stream<T>> implements IOStream<T> {
    private IOStreamAdapter(Stream<T> stream) {
        super(stream);
    }

    public static <T> IOStream<T> adapt(Stream<T> stream) {
        if (stream != null) {
            return new IOStreamAdapter(stream);
        }
        return IOStream.empty();
    }

    @Override // org.apache.commons.io.function.IOBaseStream
    public /* bridge */ /* synthetic */ IOBaseStream wrap(BaseStream baseStream) {
        return wrap((Stream) ((Stream) baseStream));
    }

    public IOStream<T> wrap(Stream<T> stream) {
        return unwrap() == stream ? this : adapt(stream);
    }
}
