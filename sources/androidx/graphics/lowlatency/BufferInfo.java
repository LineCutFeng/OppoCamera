package androidx.graphics.lowlatency;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BufferInfo.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B%\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R$\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/graphics/lowlatency/BufferInfo;", "", "width", "", "height", "frameBufferId", "(III)V", "<set-?>", "getFrameBufferId", "()I", "setFrameBufferId$graphics_core_release", "(I)V", "getHeight", "setHeight$graphics_core_release", "getWidth", "setWidth$graphics_core_release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BufferInfo {
    private int frameBufferId;
    private int height;
    private int width;

    public BufferInfo() {
        this(0, 0, 0, 7, null);
    }

    public final int getFrameBufferId() {
        return this.frameBufferId;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setFrameBufferId$graphics_core_release(int i) {
        this.frameBufferId = i;
    }

    public final void setHeight$graphics_core_release(int i) {
        this.height = i;
    }

    public final void setWidth$graphics_core_release(int i) {
        this.width = i;
    }

    public BufferInfo(int i, int i2, int i3) {
        this.width = i;
        this.height = i2;
        this.frameBufferId = i3;
    }

    public /* synthetic */ BufferInfo(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? -1 : i3);
    }
}
