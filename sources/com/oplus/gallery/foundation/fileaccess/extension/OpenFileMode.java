package com.oplus.gallery.foundation.fileaccess.extension;

import com.oplus.aiunit.filllight.data.RequestParamConstant;
import kotlin.Metadata;

/* compiled from: FileExtendedContainer.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/extension/OpenFileMode;", "", RequestParamConstant.RSP_KEY_MODE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMode", "()Ljava/lang/String;", "MODE_READ_AND_WRITE", "MODE_READ_AND_WRITE_AND_TRUNC", "MODE_READ", "gallery-fileextender_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public enum OpenFileMode {
    MODE_READ_AND_WRITE("rw"),
    MODE_READ_AND_WRITE_AND_TRUNC("rwt"),
    MODE_READ("r");
    
    private final String mode;

    OpenFileMode(String str) {
        this.mode = str;
    }

    public final String getMode() {
        return this.mode;
    }
}
