package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.kj1;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public class ClipIndexInfo implements Serializable {
    private static final long serialVersionUID = 1;
    @SerializedName(RequestParamConstant.PARAM_KEY_CLIP_INDEX)
    public int mClipIndex;
    @SerializedName("trackIndex")
    public int mTrackIndex;

    public ClipIndexInfo() {
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClipIndexInfo clipIndexInfo = (ClipIndexInfo) obj;
        if (this.mTrackIndex == clipIndexInfo.mTrackIndex && this.mClipIndex == clipIndexInfo.mClipIndex) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mTrackIndex), Integer.valueOf(this.mClipIndex));
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ClipIndexInfo{, trackIndex='");
        sb.append(this.mTrackIndex);
        sb.append(", clipIndex='");
        return kj1.a(sb, this.mClipIndex, '}');
    }

    public ClipIndexInfo(int i, int i2) {
        this.mTrackIndex = i;
        this.mClipIndex = i2;
    }
}
