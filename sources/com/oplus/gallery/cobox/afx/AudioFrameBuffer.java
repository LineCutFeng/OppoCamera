package com.oplus.gallery.cobox.afx;

import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioFrameBuffer.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u001a\b\b\u0018\u0000 +2\u00020\u0001:\u0001,B9\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003JE\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\nHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b\u0011\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/oplus/gallery/cobox/afx/AudioFrameBuffer;", "", "", "component1", "component2", "component3", "", "component4", "Ljava/nio/ByteBuffer;", "component5", "", "component6", "sampleRate", "bitDepth", "channelLayout", "pts", "bufferArray", "isRecyclable", "copy", "", "toString", "hashCode", "other", "equals", "I", "getSampleRate", "()I", "getBitDepth", "getChannelLayout", "J", "getPts", "()J", "Ljava/nio/ByteBuffer;", "getBufferArray", "()Ljava/nio/ByteBuffer;", "setBufferArray", "(Ljava/nio/ByteBuffer;)V", "Z", "()Z", "setRecyclable", "(Z)V", "<init>", "(IIIJLjava/nio/ByteBuffer;Z)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libcobox_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AudioFrameBuffer {
    public static final a Companion = new a();
    private final int bitDepth;
    private ByteBuffer bufferArray;
    private final int channelLayout;
    private boolean isRecyclable;
    private final long pts;
    private final int sampleRate;

    /* compiled from: AudioFrameBuffer.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public AudioFrameBuffer(int i, int i2, int i3, long j, ByteBuffer byteBuffer, boolean z) {
        Intrinsics.checkNotNullParameter(byteBuffer, "bufferArray");
        this.sampleRate = i;
        this.bitDepth = i2;
        this.channelLayout = i3;
        this.pts = j;
        this.bufferArray = byteBuffer;
        this.isRecyclable = z;
    }

    public static /* synthetic */ AudioFrameBuffer copy$default(AudioFrameBuffer audioFrameBuffer, int i, int i2, int i3, long j, ByteBuffer byteBuffer, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = audioFrameBuffer.sampleRate;
        }
        if ((i4 & 2) != 0) {
            i2 = audioFrameBuffer.bitDepth;
        }
        if ((i4 & 4) != 0) {
            i3 = audioFrameBuffer.channelLayout;
        }
        if ((i4 & 8) != 0) {
            j = audioFrameBuffer.pts;
        }
        if ((i4 & 16) != 0) {
            byteBuffer = audioFrameBuffer.bufferArray;
        }
        if ((i4 & 32) != 0) {
            z = audioFrameBuffer.isRecyclable;
        }
        return audioFrameBuffer.copy(i, i2, i3, j, byteBuffer, z);
    }

    public final int component1() {
        return this.sampleRate;
    }

    public final int component2() {
        return this.bitDepth;
    }

    public final int component3() {
        return this.channelLayout;
    }

    public final long component4() {
        return this.pts;
    }

    public final ByteBuffer component5() {
        return this.bufferArray;
    }

    public final boolean component6() {
        return this.isRecyclable;
    }

    public final AudioFrameBuffer copy(int i, int i2, int i3, long j, ByteBuffer byteBuffer, boolean z) {
        Intrinsics.checkNotNullParameter(byteBuffer, "bufferArray");
        return new AudioFrameBuffer(i, i2, i3, j, byteBuffer, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioFrameBuffer)) {
            return false;
        }
        AudioFrameBuffer audioFrameBuffer = (AudioFrameBuffer) obj;
        if (this.sampleRate == audioFrameBuffer.sampleRate && this.bitDepth == audioFrameBuffer.bitDepth && this.channelLayout == audioFrameBuffer.channelLayout && this.pts == audioFrameBuffer.pts && Intrinsics.areEqual(this.bufferArray, audioFrameBuffer.bufferArray) && this.isRecyclable == audioFrameBuffer.isRecyclable) {
            return true;
        }
        return false;
    }

    public final int getBitDepth() {
        return this.bitDepth;
    }

    public final ByteBuffer getBufferArray() {
        return this.bufferArray;
    }

    public final int getChannelLayout() {
        return this.channelLayout;
    }

    public final long getPts() {
        return this.pts;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        int a2 = u8b.a(this.pts, l65.a(this.channelLayout, l65.a(this.bitDepth, Integer.hashCode(this.sampleRate) * 31, 31), 31), 31);
        return Boolean.hashCode(this.isRecyclable) + ((this.bufferArray.hashCode() + a2) * 31);
    }

    public final boolean isRecyclable() {
        return this.isRecyclable;
    }

    public final void setBufferArray(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
        this.bufferArray = byteBuffer;
    }

    public final void setRecyclable(boolean z) {
        this.isRecyclable = z;
    }

    public String toString() {
        int i = this.sampleRate;
        int i2 = this.bitDepth;
        int i3 = this.channelLayout;
        long j = this.pts;
        ByteBuffer byteBuffer = this.bufferArray;
        boolean z = this.isRecyclable;
        StringBuilder a2 = bl2.a("AudioFrameBuffer(sampleRate=", i, ", bitDepth=", i2, ", channelLayout=");
        a2.append(i3);
        a2.append(", pts=");
        a2.append(j);
        a2.append(", bufferArray=");
        a2.append(byteBuffer);
        a2.append(", isRecyclable=");
        a2.append(z);
        a2.append(")");
        return a2.toString();
    }

    public /* synthetic */ AudioFrameBuffer(int i, int i2, int i3, long j, ByteBuffer byteBuffer, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, j, byteBuffer, (i4 & 32) != 0 ? true : z);
    }
}
