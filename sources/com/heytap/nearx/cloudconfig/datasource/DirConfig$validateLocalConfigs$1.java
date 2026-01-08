package com.heytap.nearx.cloudconfig.datasource;

import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.io.FileFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DirConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", BusinessConstants.AI_RECALL_RESOURCE_FILE, "Ljava/io/File;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class DirConfig$validateLocalConfigs$1 implements FileFilter {
    public static final DirConfig$validateLocalConfigs$1 INSTANCE = new DirConfig$validateLocalConfigs$1();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        Intrinsics.checkExpressionValueIsNotNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        return DirConfig.REGEX.matches(name);
    }
}
