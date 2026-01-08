package com.oplus.gallery.videoeditorpage.resource.room.bean;

import com.oplus.aiunit.vision.sl6;

/* loaded from: classes11.dex */
public abstract class Item extends sl6 {
    public static final int BUILTIN = 1;
    public static final int MAX_PROGRESS = 100;
    public static final int NO_BUILTIN = 0;
    public static final int TYPE_ALL_DOWNLOADED = Integer.MAX_VALUE;
    public static final int TYPE_ASSET_FILE = 3;
    public static final int TYPE_DEFAULT_ICON = 4;
    public static final int TYPE_DOWNLOAD_FILE = 2;
    public static final int TYPE_DOWNLOAD_ICON = 1;
    public static final int TYPE_DOWNLOAD_TEXT_TRANSLATE = 8;
    public static final int TYPE_NOT_DOWNLOADED = 0;

    public abstract int getItemDownloadState();

    public abstract String getItemUniqueId();

    public abstract String getItemVersion();

    @Override // com.oplus.aiunit.vision.sl6
    public String getName() {
        return null;
    }

    public boolean isBuiltin() {
        return false;
    }

    public boolean isDefaultIcon() {
        return false;
    }

    public boolean isNeedDownload(int i, int i2) {
        if ((i & i2) != i2) {
            return true;
        }
        return false;
    }

    public boolean isNeedDownloadFile() {
        return isNeedDownload(getItemDownloadState(), 2);
    }

    public boolean isNeedDownloadIcon() {
        return isNeedDownload(getItemDownloadState(), 1);
    }

    public boolean isNeedDownloadTextTranslate() {
        return isNeedDownload(getItemDownloadState(), 8);
    }
}
