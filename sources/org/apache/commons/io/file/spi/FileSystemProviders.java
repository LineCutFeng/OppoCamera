package org.apache.commons.io.file.spi;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import com.oplus.aiunit.vision.xh1;
import com.oplus.dmp.sdk.BusinessConstants;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.spi.FileSystemProvider;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class FileSystemProviders {
    private static final FileSystemProviders INSTALLED = new FileSystemProviders(FileSystemProvider.installedProviders());
    private final List<FileSystemProvider> providers;

    private FileSystemProviders(List<FileSystemProvider> list) {
        this.providers = list == null ? Collections.emptyList() : list;
    }

    public static FileSystemProvider getFileSystemProvider(Path path) {
        Objects.requireNonNull(path, "path");
        return path.getFileSystem().provider();
    }

    public static FileSystemProviders installed() {
        return INSTALLED;
    }

    public static /* synthetic */ boolean lambda$getFileSystemProvider$0(String str, FileSystemProvider fileSystemProvider) {
        return fileSystemProvider.getScheme().equalsIgnoreCase(str);
    }

    public FileSystemProvider getFileSystemProvider(String str) {
        Objects.requireNonNull(str, ServerHostInfo.COLUMN_SCHEMA);
        if (str.equalsIgnoreCase(BusinessConstants.AI_RECALL_RESOURCE_FILE)) {
            return FileSystems.getDefault().provider();
        }
        return this.providers.stream().filter(new xh1(str, 1)).findFirst().orElse(null);
    }

    public FileSystemProvider getFileSystemProvider(URI uri) {
        Objects.requireNonNull(uri, "uri");
        return getFileSystemProvider(uri.getScheme());
    }

    public FileSystemProvider getFileSystemProvider(URL url) {
        Objects.requireNonNull(url, MapBundleKey.MapObjKey.OBJ_URL);
        return getFileSystemProvider(url.getProtocol());
    }
}
