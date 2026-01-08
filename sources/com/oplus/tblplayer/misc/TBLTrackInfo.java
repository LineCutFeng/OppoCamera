package com.oplus.tblplayer.misc;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tblplayer.misc.ITrackInfo;
import com.oplus.tblplayer.utils.AssertUtil;
import com.oplus.tblplayer.utils.CommonUtil;
import java.util.List;

/* loaded from: classes10.dex */
public final class TBLTrackInfo implements ITrackInfo {
    private final boolean disabled;
    private final int length;
    private final int mDefaultTrackIndex;
    private final int mRendererIndex;
    private final ITrackInfo.SelectionOverride override;
    private final List<ITrackInfo.TrackInfoGroup> trackInfoGroups;
    private final int trackType;

    public TBLTrackInfo(int i, int i2, @NonNull List<ITrackInfo.TrackInfoGroup> list, boolean z, @Nullable ITrackInfo.SelectionOverride selectionOverride, int i3) {
        this.trackType = i;
        this.mRendererIndex = i2;
        this.trackInfoGroups = CommonUtil.immutableList(list);
        this.length = list.size();
        this.disabled = z;
        this.override = selectionOverride;
        this.mDefaultTrackIndex = i3;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public int getDefaultTrackIndex() {
        return this.mDefaultTrackIndex;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public int getRendererIndex() {
        return this.mRendererIndex;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public ITrackInfo.SelectionOverride getSelectionOverride() {
        return this.override;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public ITrackInfo.TrackInfoGroup getTrackInfoGroup(int i) {
        AssertUtil.checkIndex(i, 0, this.length);
        return this.trackInfoGroups.get(i);
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public int getTrackType() {
        return this.trackType;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public boolean isAutoSelected() {
        if (this.disabled || this.override != null) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public boolean isDisabled() {
        return this.disabled;
    }

    @Override // com.oplus.tblplayer.misc.ITrackInfo
    public int size() {
        return this.length;
    }
}
