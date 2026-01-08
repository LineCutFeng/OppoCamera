package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import android.graphics.PointF;
import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.tb;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zd8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFaceInfoMirror.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\bk\b\b\u0018\u00002\u00020\u0001Bå\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0010\u0012\b\b\u0002\u0010 \u001a\u00020\u0010\u0012\b\b\u0002\u0010!\u001a\u00020\u0010\u0012\b\b\u0002\u0010\"\u001a\u00020\u0010\u0012\b\b\u0002\u0010#\u001a\u00020\u0010\u0012\b\b\u0002\u0010$\u001a\u00020\u0010\u0012\b\b\u0002\u0010%\u001a\u00020\u0010\u0012\b\b\u0002\u0010&\u001a\u00020\u0010\u0012\b\b\u0002\u0010'\u001a\u00020\u0007\u0012\b\b\u0002\u0010(\u001a\u00020\u0007\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010*\u001a\u00020\u0007\u0012\b\b\u0002\u0010+\u001a\u00020\u0007¢\u0006\u0002\u0010,J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0010HÆ\u0003J\t\u0010d\u001a\u00020\u0010HÆ\u0003J\t\u0010e\u001a\u00020\u0010HÆ\u0003J\t\u0010f\u001a\u00020\u0010HÆ\u0003J\t\u0010g\u001a\u00020\u0010HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0007HÆ\u0003J\t\u0010j\u001a\u00020\u0007HÆ\u0003J\t\u0010k\u001a\u00020\u0007HÆ\u0003J\t\u0010l\u001a\u00020\u000eHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010n\u001a\u00020\u001eHÆ\u0003J\t\u0010o\u001a\u00020\u0010HÆ\u0003J\t\u0010p\u001a\u00020\u0010HÆ\u0003J\t\u0010q\u001a\u00020\u0010HÆ\u0003J\t\u0010r\u001a\u00020\u0010HÆ\u0003J\t\u0010s\u001a\u00020\u0010HÆ\u0003J\t\u0010t\u001a\u00020\u0010HÆ\u0003J\t\u0010u\u001a\u00020\u0010HÆ\u0003J\t\u0010v\u001a\u00020\u0010HÆ\u0003J\t\u0010w\u001a\u00020\u0007HÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010y\u001a\u00020\u0007HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\t\u0010{\u001a\u00020\u0007HÆ\u0003J\t\u0010|\u001a\u00020\u0007HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0018\u0010~\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010BJ\t\u0010\u001a\u00020\u000eHÆ\u0003J\n\u0010\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0010HÆ\u0003Jð\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\u00102\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020\u00102\b\b\u0002\u0010$\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010*\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u0007HÆ\u0001¢\u0006\u0003\u0010\u0001J\u0015\u0010\u0001\u001a\u00020\u000e2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0001\u001a\u00020\u0007HÖ\u0001J\n\u0010\u0001\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u001e\u0010\u001c\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u0010\"\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010!\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0016\u0010(\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0016\u0010'\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00108R\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00105R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0016\u0010\u0016\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u00105R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0016\u0010\u0017\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00105R*\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010\u0014\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u00105R\u0016\u0010\u0019\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u00108R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001e\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00105\"\u0004\bM\u0010NR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010?R\u0016\u0010+\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u00108R\u0016\u0010*\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u00108R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u00101R\u0016\u0010$\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u00105R\u0016\u0010%\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u00105R\u0018\u0010)\u001a\u0004\u0018\u00010\u001e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0016\u0010#\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u00105R\u0016\u0010\u001f\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u00105R\u0016\u0010&\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u00105R\u0016\u0010\u001b\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u00108R\u0016\u0010\u001a\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u00108R\u0016\u0010\u0011\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u00105R\u0016\u0010\u0013\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u00105R\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010U\"\u0004\b^\u0010_R\u0016\u0010 \u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u00105R\u0016\u0010\u0012\u001a\u00020\u00108\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u00105¨\u0006\u0001"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceInfoMirror;", "", "faceFeature", "", "faceEmb", "", "age", "", "faceRect", "Landroid/graphics/Rect;", "faceLandmark", "", "Landroid/graphics/PointF;", "isEyeOpen", "", "eyeOpenWidth", "", "pitch", "yaw", "roll", "facePixelMean", "faceTotalAttiScore", "faceExpressionScore", "faceHappyScore", "faceVisible", "faceQuality", "orgWidth", "orgHeight", "autoEdit", TriggerEvent.NOTIFICATION_TAG, "", "mouthOpenInnerScore", "visMouthRatio", "avgPupilCenterOffset", "avgPupilAvgCorner", "mouthDownHScore", "maxPupilCenterOffset", "maxPupilEdgeOffset", "mouthOpenOuterScore", "expreClass", "error", "messages", "fileWidth", "fileHeight", "([B[FLjava/lang/Integer;Landroid/graphics/Rect;[Landroid/graphics/PointF;ZFFFFFFFF[BIIIZLjava/lang/String;FFFFFFFFIILjava/lang/String;II)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAutoEdit", "()Z", "setAutoEdit", "(Z)V", "getAvgPupilAvgCorner", "()F", "getAvgPupilCenterOffset", "getError", "()I", "getExpreClass", "getEyeOpenWidth", "getFaceEmb", "()[F", "getFaceExpressionScore", "getFaceFeature", "()[B", "getFaceHappyScore", "getFaceLandmark", "()[Landroid/graphics/PointF;", "setFaceLandmark", "([Landroid/graphics/PointF;)V", "[Landroid/graphics/PointF;", "getFacePixelMean", "getFaceQuality", "getFaceRect", "()Landroid/graphics/Rect;", "setFaceRect", "(Landroid/graphics/Rect;)V", "getFaceTotalAttiScore", "setFaceTotalAttiScore", "(F)V", "getFaceVisible", "getFileHeight", "getFileWidth", "getMaxPupilCenterOffset", "getMaxPupilEdgeOffset", "getMessages", "()Ljava/lang/String;", "getMouthDownHScore", "getMouthOpenInnerScore", "getMouthOpenOuterScore", "getOrgHeight", "getOrgWidth", "getPitch", "getRoll", "getTag", "setTag", "(Ljava/lang/String;)V", "getVisMouthRatio", "getYaw", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "([B[FLjava/lang/Integer;Landroid/graphics/Rect;[Landroid/graphics/PointF;ZFFFFFFFF[BIIIZLjava/lang/String;FFFFFFFFIILjava/lang/String;II)Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceInfoMirror;", "equals", "other", "hashCode", "toString", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AIFaceInfoMirror {
    @SerializedName("age")
    private final Integer age;
    @SerializedName("autoEdit")
    private boolean autoEdit;
    @SerializedName("avgPupilAvgCorner")
    private final float avgPupilAvgCorner;
    @SerializedName("avgPupilCenterOffset")
    private final float avgPupilCenterOffset;
    @SerializedName("error")
    private final int error;
    @SerializedName("expreClass")
    private final int expreClass;
    @SerializedName("eyeOpenWidth")
    private final float eyeOpenWidth;
    @SerializedName("faceEmb")
    private final float[] faceEmb;
    @SerializedName("faceExpressionScore")
    private final float faceExpressionScore;
    @SerializedName("faceFeature")
    private final byte[] faceFeature;
    @SerializedName("faceHappyScore")
    private final float faceHappyScore;
    @SerializedName("faceLandmark")
    private PointF[] faceLandmark;
    @SerializedName("facePixelMean")
    private final float facePixelMean;
    @SerializedName("faceQuality")
    private final int faceQuality;
    @SerializedName("faceRect")
    private Rect faceRect;
    @SerializedName("faceTotalAttiScore")
    private float faceTotalAttiScore;
    @SerializedName("faceVisible")
    private final byte[] faceVisible;
    @SerializedName("fileHeight")
    private final int fileHeight;
    @SerializedName("fileWidth")
    private final int fileWidth;
    @SerializedName("isEyeOpen")
    private final boolean isEyeOpen;
    @SerializedName("maxPupilCenterOffset")
    private final float maxPupilCenterOffset;
    @SerializedName("maxPupilEdgeOffset")
    private final float maxPupilEdgeOffset;
    @SerializedName("message")
    private final String messages;
    @SerializedName("mouthDownHScore")
    private final float mouthDownHScore;
    @SerializedName("mouthOpenInnerScore")
    private final float mouthOpenInnerScore;
    @SerializedName("mouthOpenOuterScore")
    private final float mouthOpenOuterScore;
    @SerializedName("orgHeight")
    private final int orgHeight;
    @SerializedName("orgWidth")
    private final int orgWidth;
    @SerializedName("pitch")
    private final float pitch;
    @SerializedName("roll")
    private final float roll;
    @SerializedName(TriggerEvent.NOTIFICATION_TAG)
    private String tag;
    @SerializedName("visMouthRatio")
    private final float visMouthRatio;
    @SerializedName("yaw")
    private final float yaw;

    public AIFaceInfoMirror() {
        this(null, null, null, null, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0, 0, 0, false, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, null, 0, 0, -1, 1, null);
    }

    public final byte[] component1() {
        return this.faceFeature;
    }

    public final float component10() {
        return this.roll;
    }

    public final float component11() {
        return this.facePixelMean;
    }

    public final float component12() {
        return this.faceTotalAttiScore;
    }

    public final float component13() {
        return this.faceExpressionScore;
    }

    public final float component14() {
        return this.faceHappyScore;
    }

    public final byte[] component15() {
        return this.faceVisible;
    }

    public final int component16() {
        return this.faceQuality;
    }

    public final int component17() {
        return this.orgWidth;
    }

    public final int component18() {
        return this.orgHeight;
    }

    public final boolean component19() {
        return this.autoEdit;
    }

    public final float[] component2() {
        return this.faceEmb;
    }

    public final String component20() {
        return this.tag;
    }

    public final float component21() {
        return this.mouthOpenInnerScore;
    }

    public final float component22() {
        return this.visMouthRatio;
    }

    public final float component23() {
        return this.avgPupilCenterOffset;
    }

    public final float component24() {
        return this.avgPupilAvgCorner;
    }

    public final float component25() {
        return this.mouthDownHScore;
    }

    public final float component26() {
        return this.maxPupilCenterOffset;
    }

    public final float component27() {
        return this.maxPupilEdgeOffset;
    }

    public final float component28() {
        return this.mouthOpenOuterScore;
    }

    public final int component29() {
        return this.expreClass;
    }

    public final Integer component3() {
        return this.age;
    }

    public final int component30() {
        return this.error;
    }

    public final String component31() {
        return this.messages;
    }

    public final int component32() {
        return this.fileWidth;
    }

    public final int component33() {
        return this.fileHeight;
    }

    public final Rect component4() {
        return this.faceRect;
    }

    public final PointF[] component5() {
        return this.faceLandmark;
    }

    public final boolean component6() {
        return this.isEyeOpen;
    }

    public final float component7() {
        return this.eyeOpenWidth;
    }

    public final float component8() {
        return this.pitch;
    }

    public final float component9() {
        return this.yaw;
    }

    public final AIFaceInfoMirror copy(byte[] bArr, float[] fArr, Integer num, Rect rect, PointF[] pointFArr, boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, byte[] bArr2, int i, int i2, int i3, boolean z2, String str, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i4, int i5, String str2, int i6, int i7) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        return new AIFaceInfoMirror(bArr, fArr, num, rect, pointFArr, z, f, f2, f3, f4, f5, f6, f7, f8, bArr2, i, i2, i3, z2, str, f9, f10, f11, f12, f13, f14, f15, f16, i4, i5, str2, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIFaceInfoMirror)) {
            return false;
        }
        AIFaceInfoMirror aIFaceInfoMirror = (AIFaceInfoMirror) obj;
        if (Intrinsics.areEqual(this.faceFeature, aIFaceInfoMirror.faceFeature) && Intrinsics.areEqual(this.faceEmb, aIFaceInfoMirror.faceEmb) && Intrinsics.areEqual(this.age, aIFaceInfoMirror.age) && Intrinsics.areEqual(this.faceRect, aIFaceInfoMirror.faceRect) && Intrinsics.areEqual(this.faceLandmark, aIFaceInfoMirror.faceLandmark) && this.isEyeOpen == aIFaceInfoMirror.isEyeOpen && Float.compare(this.eyeOpenWidth, aIFaceInfoMirror.eyeOpenWidth) == 0 && Float.compare(this.pitch, aIFaceInfoMirror.pitch) == 0 && Float.compare(this.yaw, aIFaceInfoMirror.yaw) == 0 && Float.compare(this.roll, aIFaceInfoMirror.roll) == 0 && Float.compare(this.facePixelMean, aIFaceInfoMirror.facePixelMean) == 0 && Float.compare(this.faceTotalAttiScore, aIFaceInfoMirror.faceTotalAttiScore) == 0 && Float.compare(this.faceExpressionScore, aIFaceInfoMirror.faceExpressionScore) == 0 && Float.compare(this.faceHappyScore, aIFaceInfoMirror.faceHappyScore) == 0 && Intrinsics.areEqual(this.faceVisible, aIFaceInfoMirror.faceVisible) && this.faceQuality == aIFaceInfoMirror.faceQuality && this.orgWidth == aIFaceInfoMirror.orgWidth && this.orgHeight == aIFaceInfoMirror.orgHeight && this.autoEdit == aIFaceInfoMirror.autoEdit && Intrinsics.areEqual(this.tag, aIFaceInfoMirror.tag) && Float.compare(this.mouthOpenInnerScore, aIFaceInfoMirror.mouthOpenInnerScore) == 0 && Float.compare(this.visMouthRatio, aIFaceInfoMirror.visMouthRatio) == 0 && Float.compare(this.avgPupilCenterOffset, aIFaceInfoMirror.avgPupilCenterOffset) == 0 && Float.compare(this.avgPupilAvgCorner, aIFaceInfoMirror.avgPupilAvgCorner) == 0 && Float.compare(this.mouthDownHScore, aIFaceInfoMirror.mouthDownHScore) == 0 && Float.compare(this.maxPupilCenterOffset, aIFaceInfoMirror.maxPupilCenterOffset) == 0 && Float.compare(this.maxPupilEdgeOffset, aIFaceInfoMirror.maxPupilEdgeOffset) == 0 && Float.compare(this.mouthOpenOuterScore, aIFaceInfoMirror.mouthOpenOuterScore) == 0 && this.expreClass == aIFaceInfoMirror.expreClass && this.error == aIFaceInfoMirror.error && Intrinsics.areEqual(this.messages, aIFaceInfoMirror.messages) && this.fileWidth == aIFaceInfoMirror.fileWidth && this.fileHeight == aIFaceInfoMirror.fileHeight) {
            return true;
        }
        return false;
    }

    public final Integer getAge() {
        return this.age;
    }

    public final boolean getAutoEdit() {
        return this.autoEdit;
    }

    public final float getAvgPupilAvgCorner() {
        return this.avgPupilAvgCorner;
    }

    public final float getAvgPupilCenterOffset() {
        return this.avgPupilCenterOffset;
    }

    public final int getError() {
        return this.error;
    }

    public final int getExpreClass() {
        return this.expreClass;
    }

    public final float getEyeOpenWidth() {
        return this.eyeOpenWidth;
    }

    public final float[] getFaceEmb() {
        return this.faceEmb;
    }

    public final float getFaceExpressionScore() {
        return this.faceExpressionScore;
    }

    public final byte[] getFaceFeature() {
        return this.faceFeature;
    }

    public final float getFaceHappyScore() {
        return this.faceHappyScore;
    }

    public final PointF[] getFaceLandmark() {
        return this.faceLandmark;
    }

    public final float getFacePixelMean() {
        return this.facePixelMean;
    }

    public final int getFaceQuality() {
        return this.faceQuality;
    }

    public final Rect getFaceRect() {
        return this.faceRect;
    }

    public final float getFaceTotalAttiScore() {
        return this.faceTotalAttiScore;
    }

    public final byte[] getFaceVisible() {
        return this.faceVisible;
    }

    public final int getFileHeight() {
        return this.fileHeight;
    }

    public final int getFileWidth() {
        return this.fileWidth;
    }

    public final float getMaxPupilCenterOffset() {
        return this.maxPupilCenterOffset;
    }

    public final float getMaxPupilEdgeOffset() {
        return this.maxPupilEdgeOffset;
    }

    public final String getMessages() {
        return this.messages;
    }

    public final float getMouthDownHScore() {
        return this.mouthDownHScore;
    }

    public final float getMouthOpenInnerScore() {
        return this.mouthOpenInnerScore;
    }

    public final float getMouthOpenOuterScore() {
        return this.mouthOpenOuterScore;
    }

    public final int getOrgHeight() {
        return this.orgHeight;
    }

    public final int getOrgWidth() {
        return this.orgWidth;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final String getTag() {
        return this.tag;
    }

    public final float getVisMouthRatio() {
        return this.visMouthRatio;
    }

    public final float getYaw() {
        return this.yaw;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr = this.faceFeature;
        int i7 = 0;
        if (bArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(bArr);
        }
        int i8 = i * 31;
        float[] fArr = this.faceEmb;
        if (fArr == null) {
            i2 = 0;
        } else {
            i2 = Arrays.hashCode(fArr);
        }
        int i9 = (i8 + i2) * 31;
        Integer num = this.age;
        if (num == null) {
            i3 = 0;
        } else {
            i3 = num.hashCode();
        }
        int i10 = (i9 + i3) * 31;
        Rect rect = this.faceRect;
        if (rect == null) {
            i4 = 0;
        } else {
            i4 = rect.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        PointF[] pointFArr = this.faceLandmark;
        if (pointFArr == null) {
            i5 = 0;
        } else {
            i5 = Arrays.hashCode(pointFArr);
        }
        int i12 = (i11 + i5) * 31;
        boolean z = this.isEyeOpen;
        int i13 = 1;
        if (z) {
            z = true;
        }
        int i14 = z ? 1 : 0;
        int i15 = z ? 1 : 0;
        int i16 = z ? 1 : 0;
        int a2 = ym4.a(this.faceHappyScore, ym4.a(this.faceExpressionScore, ym4.a(this.faceTotalAttiScore, ym4.a(this.facePixelMean, ym4.a(this.roll, ym4.a(this.yaw, ym4.a(this.pitch, ym4.a(this.eyeOpenWidth, (i12 + i14) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        byte[] bArr2 = this.faceVisible;
        if (bArr2 == null) {
            i6 = 0;
        } else {
            i6 = Arrays.hashCode(bArr2);
        }
        int a3 = l65.a(this.orgHeight, l65.a(this.orgWidth, l65.a(this.faceQuality, (a2 + i6) * 31, 31), 31), 31);
        boolean z2 = this.autoEdit;
        if (!z2) {
            i13 = z2 ? 1 : 0;
        }
        int a4 = l65.a(this.error, l65.a(this.expreClass, ym4.a(this.mouthOpenOuterScore, ym4.a(this.maxPupilEdgeOffset, ym4.a(this.maxPupilCenterOffset, ym4.a(this.mouthDownHScore, ym4.a(this.avgPupilAvgCorner, ym4.a(this.avgPupilCenterOffset, ym4.a(this.visMouthRatio, ym4.a(this.mouthOpenInnerScore, nl.b(this.tag, (a3 + i13) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.messages;
        if (str != null) {
            i7 = str.hashCode();
        }
        return Integer.hashCode(this.fileHeight) + l65.a(this.fileWidth, (a4 + i7) * 31, 31);
    }

    public final boolean isEyeOpen() {
        return this.isEyeOpen;
    }

    public final void setAutoEdit(boolean z) {
        this.autoEdit = z;
    }

    public final void setFaceLandmark(PointF[] pointFArr) {
        this.faceLandmark = pointFArr;
    }

    public final void setFaceRect(Rect rect) {
        this.faceRect = rect;
    }

    public final void setFaceTotalAttiScore(float f) {
        this.faceTotalAttiScore = f;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AIFaceInfoMirror(faceFeature=");
        tb.b(this.faceFeature, sb, ", faceEmb=");
        zd8.a(this.faceEmb, sb, ", age=");
        sb.append(this.age);
        sb.append(", faceRect=");
        sb.append(this.faceRect);
        sb.append(", faceLandmark=");
        sb.append(Arrays.toString(this.faceLandmark));
        sb.append(", isEyeOpen=");
        sb.append(this.isEyeOpen);
        sb.append(", eyeOpenWidth=");
        sb.append(this.eyeOpenWidth);
        sb.append(", pitch=");
        sb.append(this.pitch);
        sb.append(", yaw=");
        sb.append(this.yaw);
        sb.append(", roll=");
        sb.append(this.roll);
        sb.append(", facePixelMean=");
        sb.append(this.facePixelMean);
        sb.append(", faceTotalAttiScore=");
        sb.append(this.faceTotalAttiScore);
        sb.append(", faceExpressionScore=");
        sb.append(this.faceExpressionScore);
        sb.append(", faceHappyScore=");
        sb.append(this.faceHappyScore);
        sb.append(", faceVisible=");
        tb.b(this.faceVisible, sb, ", faceQuality=");
        sb.append(this.faceQuality);
        sb.append(", orgWidth=");
        sb.append(this.orgWidth);
        sb.append(", orgHeight=");
        sb.append(this.orgHeight);
        sb.append(", autoEdit=");
        sb.append(this.autoEdit);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", mouthOpenInnerScore=");
        sb.append(this.mouthOpenInnerScore);
        sb.append(", visMouthRatio=");
        sb.append(this.visMouthRatio);
        sb.append(", avgPupilCenterOffset=");
        sb.append(this.avgPupilCenterOffset);
        sb.append(", avgPupilAvgCorner=");
        sb.append(this.avgPupilAvgCorner);
        sb.append(", mouthDownHScore=");
        sb.append(this.mouthDownHScore);
        sb.append(", maxPupilCenterOffset=");
        sb.append(this.maxPupilCenterOffset);
        sb.append(", maxPupilEdgeOffset=");
        sb.append(this.maxPupilEdgeOffset);
        sb.append(", mouthOpenOuterScore=");
        sb.append(this.mouthOpenOuterScore);
        sb.append(", expreClass=");
        sb.append(this.expreClass);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", messages=");
        sb.append(this.messages);
        sb.append(", fileWidth=");
        sb.append(this.fileWidth);
        sb.append(", fileHeight=");
        return kj1.a(sb, this.fileHeight, ')');
    }

    public AIFaceInfoMirror(byte[] bArr, float[] fArr, Integer num, Rect rect, PointF[] pointFArr, boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, byte[] bArr2, int i, int i2, int i3, boolean z2, String str, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i4, int i5, String str2, int i6, int i7) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.faceFeature = bArr;
        this.faceEmb = fArr;
        this.age = num;
        this.faceRect = rect;
        this.faceLandmark = pointFArr;
        this.isEyeOpen = z;
        this.eyeOpenWidth = f;
        this.pitch = f2;
        this.yaw = f3;
        this.roll = f4;
        this.facePixelMean = f5;
        this.faceTotalAttiScore = f6;
        this.faceExpressionScore = f7;
        this.faceHappyScore = f8;
        this.faceVisible = bArr2;
        this.faceQuality = i;
        this.orgWidth = i2;
        this.orgHeight = i3;
        this.autoEdit = z2;
        this.tag = str;
        this.mouthOpenInnerScore = f9;
        this.visMouthRatio = f10;
        this.avgPupilCenterOffset = f11;
        this.avgPupilAvgCorner = f12;
        this.mouthDownHScore = f13;
        this.maxPupilCenterOffset = f14;
        this.maxPupilEdgeOffset = f15;
        this.mouthOpenOuterScore = f16;
        this.expreClass = i4;
        this.error = i5;
        this.messages = str2;
        this.fileWidth = i6;
        this.fileHeight = i7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AIFaceInfoMirror(byte[] r34, float[] r35, java.lang.Integer r36, android.graphics.Rect r37, android.graphics.PointF[] r38, boolean r39, float r40, float r41, float r42, float r43, float r44, float r45, float r46, float r47, byte[] r48, int r49, int r50, int r51, boolean r52, java.lang.String r53, float r54, float r55, float r56, float r57, float r58, float r59, float r60, float r61, int r62, int r63, java.lang.String r64, int r65, int r66, int r67, int r68, kotlin.jvm.internal.DefaultConstructorMarker r69) {
        /*
        // Method dump skipped, instructions count: 394
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aibesttake.data.AIFaceInfoMirror.<init>(byte[], float[], java.lang.Integer, android.graphics.Rect, android.graphics.PointF[], boolean, float, float, float, float, float, float, float, float, byte[], int, int, int, boolean, java.lang.String, float, float, float, float, float, float, float, float, int, int, java.lang.String, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
