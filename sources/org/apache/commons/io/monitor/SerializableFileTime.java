package org.apache.commons.io.monitor;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.file.attribute.FileTimes;

/* access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class SerializableFileTime implements Serializable {
    static final SerializableFileTime EPOCH = new SerializableFileTime(FileTimes.EPOCH);
    private static final long serialVersionUID = 1;
    private FileTime fileTime;

    public SerializableFileTime(FileTime fileTime) {
        Objects.requireNonNull(fileTime);
        this.fileTime = fileTime;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        this.fileTime = FileTime.from((Instant) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(this.fileTime.toInstant());
    }

    public int compareTo(FileTime fileTime) {
        return this.fileTime.compareTo(fileTime);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SerializableFileTime)) {
            return false;
        }
        return Objects.equals(this.fileTime, ((SerializableFileTime) obj).fileTime);
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this.fileTime.hashCode();
    }

    public long to(TimeUnit timeUnit) {
        return this.fileTime.to(timeUnit);
    }

    public Instant toInstant() {
        return this.fileTime.toInstant();
    }

    public long toMillis() {
        return this.fileTime.toMillis();
    }

    @Override // java.lang.Object
    public String toString() {
        return this.fileTime.toString();
    }

    public FileTime unwrap() {
        return this.fileTime;
    }
}
