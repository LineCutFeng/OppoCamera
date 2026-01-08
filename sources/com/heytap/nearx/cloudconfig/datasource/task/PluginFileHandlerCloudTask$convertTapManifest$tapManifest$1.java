package com.heytap.nearx.cloudconfig.datasource.task;

import com.heytap.nearx.cloudconfig.stat.Const;
import java.io.File;
import java.io.FileFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PluginFileHandlerCloudTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class PluginFileHandlerCloudTask$convertTapManifest$tapManifest$1 implements FileFilter {
    public static final PluginFileHandlerCloudTask$convertTapManifest$tapManifest$1 INSTANCE = new PluginFileHandlerCloudTask$convertTapManifest$tapManifest$1();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        Intrinsics.checkExpressionValueIsNotNull(file, "it");
        return Intrinsics.areEqual(file.getName(), Const.TAPMANIFEST);
    }
}
