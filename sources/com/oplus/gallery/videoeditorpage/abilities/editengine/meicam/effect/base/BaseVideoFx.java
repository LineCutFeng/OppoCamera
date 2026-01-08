package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base;

import com.meicam.sdk.NvsFxDescription;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseVideoFx.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 .2\u00020\u0001:\u0001.B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020\u0003J\u0018\u0010*\u001a\u00020+2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0016J\b\u0010-\u001a\u00020\u0003H\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR2\u0010\u001e\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001fj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001` 8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000b¨\u0006/"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/base/BaseVideoFx;", "Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/base/BaseVideoTimelineEffect;", "name", "", "type", "", "(Ljava/lang/String;I)V", "chName", "getChName", "()Ljava/lang/String;", "setChName", "(Ljava/lang/String;)V", "effectName", "getEffectName", "setEffectName", "enName", "getEnName", "setEnName", "fxId", "", "getFxId", "()J", "setFxId", "(J)V", "strength", "", "getStrength", "()F", "setStrength", "(F)V", "stringParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getType", "()I", "setType", "(I)V", "zhName", "getZhName", "setZhName", "getStringValue", NvsFxDescription.ParamInfoObject.PARAM_NAME, "setStringValue", "", "value", "toString", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public class BaseVideoFx extends BaseVideoTimelineEffect {
    public static final String CONFIG = "config";
    public static final Companion Companion = new Companion(null);
    public static final String SHADER_PASS_DIR = "pass";
    public static final String TAG = "BaseVideoFx";
    public static final int TYPE_AI_CUSTOMER_FX = 4;
    public static final int TYPE_BUILT_IN_FX = 1;
    public static final int TYPE_CUSTOMER_FX = 2;
    public static final int TYPE_PACKAGED_FX = 0;
    private String effectName;
    private long fxId;
    private float strength;
    @JvmField
    public HashMap<String, String> stringParams;
    private int type;
    private String zhName = "";
    private String chName = "";
    private String enName = "";

    /* compiled from: BaseVideoFx.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/base/BaseVideoFx$Companion;", "", "()V", "CONFIG", "", "SHADER_PASS_DIR", "TAG", "TYPE_AI_CUSTOMER_FX", "", "TYPE_BUILT_IN_FX", "TYPE_CUSTOMER_FX", "TYPE_PACKAGED_FX", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BaseVideoFx(String str, int i) {
        super(str);
        this.type = i;
    }

    public final String getChName() {
        return this.chName;
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final String getEnName() {
        return this.enName;
    }

    public final long getFxId() {
        return this.fxId;
    }

    public float getStrength() {
        return this.strength;
    }

    public final String getStringValue(String str) {
        HashMap<String, String> hashMap;
        Intrinsics.checkNotNullParameter(str, NvsFxDescription.ParamInfoObject.PARAM_NAME);
        HashMap<String, String> hashMap2 = this.stringParams;
        boolean z = false;
        if (hashMap2 != null && hashMap2.containsKey(str)) {
            z = true;
        }
        if (!z || (hashMap = this.stringParams) == null) {
            return null;
        }
        return hashMap.get(str);
    }

    public final int getType() {
        return this.type;
    }

    public final String getZhName() {
        return this.zhName;
    }

    public final void setChName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chName = str;
    }

    public final void setEffectName(String str) {
        this.effectName = str;
    }

    public final void setEnName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enName = str;
    }

    public final void setFxId(long j) {
        this.fxId = j;
    }

    public void setStrength(float f) {
        this.strength = f;
    }

    public void setStringValue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, NvsFxDescription.ParamInfoObject.PARAM_NAME);
        Intrinsics.checkNotNullParameter(str2, "value");
        HashMap<String, String> hashMap = this.stringParams;
        if (hashMap != null) {
            hashMap.put(str, str2);
        }
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setZhName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zhName = str;
    }

    public String toString() {
        return "BaseVideoFx(type=" + this.type + ",inTime=" + getInTime() + ", zhName=" + this.zhName + ", outTime=" + getOutTime() + ", trackIndex=" + getTrackIndex();
    }
}
