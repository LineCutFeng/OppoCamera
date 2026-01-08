package com.oplus.ocs.ipu.watermark.masterwatermark.aimasterwatermark;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;

/* loaded from: classes11.dex */
public class AiWatermarkElementExtInfo {
    public static final int AI_CONTENT_MAX_LENGTH = 512;
    public static final int BITMAP_NAME_MAX_LENGTH = 256;
    public static final int CONTENT_MAX_LENGTH = 512;
    public static final int INT_FOR_BOOL_SIZE = 1;
    public static final int INT_SIZE = 4;
    public static final int SHORT_SIZE = 2;
    public short bitmapType;
    public int elementId;
    public short textSource;
    public String content = "";
    public String aiContent = "";
    public String bitmapResName = "";
    public String bitmap = "";
    public boolean visible = true;

    public int byteCount() {
        return 1545;
    }

    public ByteBuffer toByteBuffer() {
        ByteBuffer allocate = ByteBuffer.allocate(byteCount());
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(this.elementId);
        allocate.putShort(this.textSource);
        ByteBuffer allocate2 = ByteBuffer.allocate(512);
        allocate2.put(this.content.getBytes(StandardCharsets.UTF_8));
        allocate.put(allocate2.array());
        ByteBuffer allocate3 = ByteBuffer.allocate(512);
        allocate3.put(this.aiContent.getBytes(StandardCharsets.UTF_8));
        allocate.put(allocate3.array());
        ByteBuffer allocate4 = ByteBuffer.allocate(256);
        allocate4.put(this.bitmapResName.getBytes(StandardCharsets.UTF_8));
        allocate.put(allocate4.array());
        allocate.putShort(this.bitmapType);
        ByteBuffer allocate5 = ByteBuffer.allocate(256);
        allocate5.put(this.bitmap.getBytes(StandardCharsets.UTF_8));
        allocate.put(allocate5.array());
        allocate.put(this.visible ? (byte) 1 : 0);
        return allocate;
    }
}
