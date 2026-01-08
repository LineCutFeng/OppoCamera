package com.oplus.tbl.exoplayer2.drm;

import com.oplus.tbl.exoplayer2.drm.ExoMediaDrm;
import java.util.UUID;

/* loaded from: classes11.dex */
public interface MediaDrmCallback {
    byte[] executeKeyRequest(UUID uuid, ExoMediaDrm.KeyRequest keyRequest);

    byte[] executeProvisionRequest(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest);
}
