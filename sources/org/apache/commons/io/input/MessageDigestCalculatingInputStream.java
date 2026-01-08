package org.apache.commons.io.input;

import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.input.ObservableInputStream;

@Deprecated
/* loaded from: classes3.dex */
public class MessageDigestCalculatingInputStream extends ObservableInputStream {
    private static final String DEFAULT_ALGORITHM = "MD5";
    private final MessageDigest messageDigest;

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<MessageDigestCalculatingInputStream, Builder> {
        private MessageDigest messageDigest;

        public Builder() {
            try {
                this.messageDigest = MessageDigestCalculatingInputStream.getDefaultMessageDigest();
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException(e);
            }
        }

        public void setMessageDigest(MessageDigest messageDigest) {
            this.messageDigest = messageDigest;
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public MessageDigestCalculatingInputStream get() {
            return new MessageDigestCalculatingInputStream(getInputStream(), this.messageDigest);
        }

        public void setMessageDigest(String str) {
            this.messageDigest = MessageDigest.getInstance(str);
        }
    }

    /* loaded from: classes3.dex */
    public static class MessageDigestMaintainingObserver extends ObservableInputStream.Observer {
        private final MessageDigest messageDigest;

        public MessageDigestMaintainingObserver(MessageDigest messageDigest) {
            Objects.requireNonNull(messageDigest, "messageDigest");
            this.messageDigest = messageDigest;
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        public void data(byte[] bArr, int i, int i2) {
            this.messageDigest.update(bArr, i, i2);
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        public void data(int i) {
            this.messageDigest.update((byte) i);
        }
    }

    @Deprecated
    public MessageDigestCalculatingInputStream(InputStream inputStream) {
        this(inputStream, getDefaultMessageDigest());
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MessageDigest getDefaultMessageDigest() {
        return MessageDigest.getInstance("MD5");
    }

    public MessageDigest getMessageDigest() {
        return this.messageDigest;
    }

    @Deprecated
    public MessageDigestCalculatingInputStream(InputStream inputStream, MessageDigest messageDigest) {
        super(inputStream, new MessageDigestMaintainingObserver(messageDigest));
        this.messageDigest = messageDigest;
    }

    @Deprecated
    public MessageDigestCalculatingInputStream(InputStream inputStream, String str) {
        this(inputStream, MessageDigest.getInstance(str));
    }
}
