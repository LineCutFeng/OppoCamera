package com.oplus.tblplayer.misc;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.wic;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.utils.AssertUtil;
import com.oplus.tblplayer.utils.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class MediaUrl implements Parcelable {
    private static final String SCHEME_ASSET;
    private static final String SCHEME_CONTENT;
    private static final String SCHEME_DATA;
    private static final String SCHEME_LOCAL;
    private static final String SCHEME_RAW;
    private static final String SCHEME_RTMP;
    private static final String TAG;
    @Nullable
    private final List<PlaybackProperties> backupUrlList;
    private int backupUrlListIndex = 0;
    @Nullable
    public final CipherConfiguration cipherConfiguration;
    public final long clipEndPositionMs;
    public final long clipStartPositionMs;
    public final int loopCount;
    @NonNull
    public final String mediaId;
    @NonNull
    public PlaybackProperties playbackProperties;
    public static final CacheKeyFactory DEFAULT_CACHE_KEY_FACTORY = new wic();
    public static final Parcelable.Creator<MediaUrl> CREATOR = new Parcelable.Creator<MediaUrl>() { // from class: com.oplus.tblplayer.misc.MediaUrl.1
        @Override // android.os.Parcelable.Creator
        public MediaUrl createFromParcel(Parcel parcel) {
            return new MediaUrl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MediaUrl[] newArray(int i) {
            return new MediaUrl[i];
        }
    };

    /* loaded from: classes10.dex */
    public static class Builder {
        private List<PlaybackProperties> backupUrls;
        private CacheKeyFactory cacheKeyFactory;
        private long clipEndPositionMs;
        private long clipStartPositionMs;
        private byte[] encryptionIv;
        private byte[] encryptionKey;
        private FileDescriptorProperties fdProperties;
        private Map<String, String> headers;
        private int loopCount;
        @Nullable
        private String mediaId;
        private String overrideExtension;
        private String transformation;
        private Uri uri;
        private String userAgent;

        public Builder(@NonNull String str) {
            this(Uri.parse(str));
        }

        public Builder addBackupSourceUrl(@NonNull String str) {
            return addBackupSourceUrl(Uri.parse(str));
        }

        public MediaUrl build() {
            CipherConfiguration cipherConfiguration;
            String str;
            Assertions.checkNotNull(this.uri);
            List<PlaybackProperties> list = null;
            if (this.transformation != null) {
                cipherConfiguration = new CipherConfiguration(this.transformation, this.encryptionKey, this.encryptionIv);
            } else {
                cipherConfiguration = null;
            }
            Uri uri = this.uri;
            String str2 = this.overrideExtension;
            FileDescriptorProperties fileDescriptorProperties = this.fdProperties;
            String str3 = this.userAgent;
            Map<String, String> map = this.headers;
            CacheKeyFactory cacheKeyFactory = this.cacheKeyFactory;
            if (cacheKeyFactory != null) {
                str = cacheKeyFactory.buildCacheKey(uri);
            } else {
                str = MediaUrl.DEFAULT_CACHE_KEY_FACTORY.buildCacheKey(uri);
            }
            PlaybackProperties playbackProperties = new PlaybackProperties(uri, null, str2, fileDescriptorProperties, str3, map, str);
            String str4 = this.mediaId;
            if (str4 == null) {
                str4 = this.uri.toString();
            }
            this.mediaId = str4;
            String str5 = this.mediaId;
            if (this.backupUrls.size() != 0) {
                list = this.backupUrls;
            }
            return new MediaUrl(str5, playbackProperties, list, this.loopCount, this.clipStartPositionMs, this.clipEndPositionMs, cipherConfiguration);
        }

        public Builder setCacheKeyFactory(CacheKeyFactory cacheKeyFactory) {
            this.cacheKeyFactory = cacheKeyFactory;
            return this;
        }

        public Builder setCipherConfiguration(String str, String str2, String str3) {
            Assertions.checkArgument(!TextUtils.isEmpty(str));
            Assertions.checkArgument(!TextUtils.isEmpty(str2));
            Assertions.checkArgument(!TextUtils.isEmpty(str3));
            this.transformation = str;
            this.encryptionKey = str2.getBytes();
            this.encryptionIv = str3.getBytes();
            return this;
        }

        public Builder setClipEndPositionMs(long j) {
            this.clipEndPositionMs = j;
            return this;
        }

        public Builder setClipStartPositionMs(long j) {
            this.clipStartPositionMs = j;
            return this;
        }

        public Builder setFileDescriptor(@NonNull ParcelFileDescriptor parcelFileDescriptor, long j, long j2) {
            this.fdProperties = new FileDescriptorProperties((ParcelFileDescriptor) AssertUtil.checkNotNull(parcelFileDescriptor), j, j2);
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.headers = map;
            return this;
        }

        public Builder setLoopCount(int i) {
            this.loopCount = i;
            return this;
        }

        public Builder setOverrideExtension(String str) {
            this.overrideExtension = str;
            return this;
        }

        public Builder setUserAgent(String str) {
            this.userAgent = str;
            return this;
        }

        public Builder(@NonNull String str, @Nullable Map<String, String> map) {
            this(Uri.parse(str), map);
        }

        public Builder addBackupSourceUrl(@NonNull Uri uri) {
            return addBackupSourceUrl(uri, (Map<String, String>) null);
        }

        public Builder(@NonNull Uri uri) {
            this(uri, (Map<String, String>) null);
        }

        public Builder addBackupSourceUrl(@NonNull String str, @Nullable Map<String, String> map) {
            return addBackupSourceUrl(Uri.parse(str), map);
        }

        public Builder(@NonNull Uri uri, @Nullable Map<String, String> map) {
            this.clipEndPositionMs = Long.MIN_VALUE;
            this.uri = uri;
            this.headers = map;
            this.backupUrls = new ArrayList(5);
        }

        public Builder addBackupSourceUrl(@NonNull Uri uri, @Nullable Map<String, String> map) {
            PlaybackProperties playbackProperties = new PlaybackProperties(uri, null, null, null, null, map, null);
            if (!this.backupUrls.contains(playbackProperties)) {
                this.backupUrls.add(playbackProperties);
            }
            return this;
        }
    }

    /* loaded from: classes10.dex */
    public interface CacheKeyFactory {
        String buildCacheKey(Uri uri);
    }

    /* loaded from: classes10.dex */
    public static final class CipherConfiguration implements Parcelable {
        public static final Parcelable.Creator<CipherConfiguration> CREATOR = new Parcelable.Creator<CipherConfiguration>() { // from class: com.oplus.tblplayer.misc.MediaUrl.CipherConfiguration.1
            @Override // android.os.Parcelable.Creator
            public CipherConfiguration createFromParcel(Parcel parcel) {
                return new CipherConfiguration(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public CipherConfiguration[] newArray(int i) {
                return new CipherConfiguration[i];
            }
        };
        public final byte[] encryptionIv;
        public final byte[] encryptionKey;
        public final String transformation;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CipherConfiguration)) {
                return false;
            }
            CipherConfiguration cipherConfiguration = (CipherConfiguration) obj;
            if (!Util.areEqual(this.transformation, cipherConfiguration.transformation) || !Arrays.equals(this.encryptionKey, cipherConfiguration.encryptionKey) || !Arrays.equals(this.encryptionIv, cipherConfiguration.encryptionIv)) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public int hashCode() {
            int hashCode = Arrays.hashCode(this.encryptionKey);
            return Arrays.hashCode(this.encryptionIv) + ((hashCode + (Objects.hash(this.transformation) * 31)) * 31);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.transformation);
            parcel.writeByteArray(this.encryptionKey);
            parcel.writeByteArray(this.encryptionIv);
        }

        private CipherConfiguration(String str, byte[] bArr, byte[] bArr2) {
            this.transformation = str;
            this.encryptionKey = bArr;
            this.encryptionIv = bArr2;
        }

        public CipherConfiguration(Parcel parcel) {
            this.transformation = parcel.readString();
            this.encryptionKey = parcel.createByteArray();
            this.encryptionIv = parcel.createByteArray();
        }
    }

    /* loaded from: classes10.dex */
    public static final class FileDescriptorProperties implements Parcelable {
        public static final Parcelable.Creator<FileDescriptorProperties> CREATOR = new Parcelable.Creator<FileDescriptorProperties>() { // from class: com.oplus.tblplayer.misc.MediaUrl.FileDescriptorProperties.1
            @Override // android.os.Parcelable.Creator
            public FileDescriptorProperties createFromParcel(Parcel parcel) {
                return new FileDescriptorProperties(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public FileDescriptorProperties[] newArray(int i) {
                return new FileDescriptorProperties[i];
            }
        };
        public long length;
        public long offset;
        @NonNull
        public final ParcelFileDescriptor pfd;

        private void adjustedOffsetAndLength(long j, long j2) {
            long j3;
            long j4;
            if (j < 0) {
                j3 = 0;
            } else {
                j3 = j;
            }
            this.offset = j3;
            if (j2 < 0) {
                j4 = 0;
            } else {
                j4 = j2;
            }
            this.length = j4;
            if (j4 > Long.MAX_VALUE - j3) {
                this.length = Long.MAX_VALUE - j3;
            }
            long statSize = this.pfd.getStatSize();
            if (statSize != -1) {
                if (this.offset > statSize) {
                    this.offset = statSize;
                    this.length = 0;
                }
                long j5 = this.offset;
                if (this.length + j5 > statSize) {
                    this.length = statSize - j5;
                }
            }
            if (this.offset != j || this.length != j2) {
                LogUtil.dfmt(MediaUrl.TAG, "offset/length adjusted from %d/%d to %d/%d", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.offset), Long.valueOf(this.length));
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileDescriptorProperties)) {
                return false;
            }
            FileDescriptorProperties fileDescriptorProperties = (FileDescriptorProperties) obj;
            if (!this.pfd.equals(fileDescriptorProperties.pfd) || !Util.areEqual(Long.valueOf(this.offset), Long.valueOf(fileDescriptorProperties.offset)) || !Util.areEqual(Long.valueOf(this.length), Long.valueOf(fileDescriptorProperties.length))) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public int hashCode() {
            long j = this.offset;
            long j2 = this.length;
            return (((this.pfd.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFileDescriptor(this.pfd.getFileDescriptor());
            parcel.writeLong(this.offset);
            parcel.writeLong(this.length);
        }

        private FileDescriptorProperties(@NonNull ParcelFileDescriptor parcelFileDescriptor, long j, long j2) {
            this.pfd = parcelFileDescriptor;
            adjustedOffsetAndLength(j, j2);
        }

        public FileDescriptorProperties(Parcel parcel) {
            this.pfd = parcel.readFileDescriptor();
            this.offset = parcel.readLong();
            this.length = parcel.readLong();
        }
    }

    /* loaded from: classes10.dex */
    public static final class PlaybackProperties implements Parcelable {
        public static final Parcelable.Creator<PlaybackProperties> CREATOR = new Parcelable.Creator<PlaybackProperties>() { // from class: com.oplus.tblplayer.misc.MediaUrl.PlaybackProperties.1
            @Override // android.os.Parcelable.Creator
            public PlaybackProperties createFromParcel(Parcel parcel) {
                return new PlaybackProperties(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public PlaybackProperties[] newArray(int i) {
                return new PlaybackProperties[i];
            }
        };
        @Nullable
        public final String customCacheKey;
        @Nullable
        public final FileDescriptorProperties fdProperties;
        @Nullable
        public final Map<String, String> headers;
        @Nullable
        public final String mimeType;
        @Nullable
        public final String overrideExtension;
        @NonNull
        public final Uri uri;
        @Nullable
        public final String userAgent;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaybackProperties)) {
                return false;
            }
            PlaybackProperties playbackProperties = (PlaybackProperties) obj;
            if (!this.uri.equals(playbackProperties.uri) || !Util.areEqual(this.mimeType, playbackProperties.mimeType) || !Util.areEqual(this.overrideExtension, playbackProperties.overrideExtension) || !Util.areEqual(this.fdProperties, playbackProperties.fdProperties) || !Util.areEqual(this.userAgent, playbackProperties.userAgent) || !Util.areEqual(this.headers, playbackProperties.headers) || !Util.areEqual(this.customCacheKey, playbackProperties.customCacheKey)) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int hashCode = this.uri.hashCode() * 31;
            String str = this.mimeType;
            int i6 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 31;
            String str2 = this.overrideExtension;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 31;
            FileDescriptorProperties fileDescriptorProperties = this.fdProperties;
            if (fileDescriptorProperties != null) {
                i3 = fileDescriptorProperties.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 31;
            String str3 = this.userAgent;
            if (str3 != null) {
                i4 = str3.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 31;
            Map<String, String> map = this.headers;
            if (map != null) {
                i5 = map.hashCode();
            } else {
                i5 = 0;
            }
            int i11 = (i10 + i5) * 31;
            String str4 = this.customCacheKey;
            if (str4 != null) {
                i6 = str4.hashCode();
            }
            return i11 + i6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.uri, i);
            parcel.writeString(this.mimeType);
            parcel.writeString(this.overrideExtension);
            parcel.writeParcelable(this.fdProperties, i);
            parcel.writeString(this.userAgent);
            parcel.writeMap(this.headers);
            parcel.writeString(this.customCacheKey);
        }

        private PlaybackProperties(@NonNull Uri uri, @Nullable String str, @Nullable String str2, @Nullable FileDescriptorProperties fileDescriptorProperties, @Nullable String str3, @Nullable Map<String, String> map, @Nullable String str4) {
            this.uri = uri;
            this.mimeType = str;
            this.overrideExtension = str2;
            this.fdProperties = fileDescriptorProperties;
            this.userAgent = str3;
            this.headers = map;
            this.customCacheKey = str4;
        }

        public PlaybackProperties(Parcel parcel) {
            this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
            this.mimeType = parcel.readString();
            this.overrideExtension = parcel.readString();
            this.fdProperties = (FileDescriptorProperties) parcel.readParcelable(FileDescriptorProperties.class.getClassLoader());
            this.userAgent = parcel.readString();
            this.headers = parcel.readHashMap(String.class.getClassLoader());
            this.customCacheKey = parcel.readString();
        }
    }

    public MediaUrl(@NonNull String str, @NonNull PlaybackProperties playbackProperties, @Nullable List<PlaybackProperties> list, int i, long j, long j2, @Nullable CipherConfiguration cipherConfiguration) {
        this.mediaId = str;
        this.playbackProperties = playbackProperties;
        this.backupUrlList = list;
        this.loopCount = i;
        this.clipStartPositionMs = j;
        this.clipEndPositionMs = j2;
        this.cipherConfiguration = cipherConfiguration;
    }

    public static MediaUrl fromUri(String str) {
        return new Builder(str).build();
    }

    private int inferContentType2(Uri uri) {
        String queryParameter;
        String path = uri.getPath();
        if (path != null && (Util.toLowerInvariant(path).endsWith(Constants.URL_OVERRIDE_EXTENSION_M3U8) || uri.toString().endsWith(Constants.URL_OVERRIDE_EXTENSION_M3U8))) {
            return 2;
        }
        if (uri.isOpaque() || (queryParameter = uri.getQueryParameter("ext")) == null || !queryParameter.equals(Constants.URL_OVERRIDE_EXTENSION_M3U8)) {
            return 3;
        }
        return 2;
    }

    public static /* synthetic */ String lambda$static$0(Uri uri) {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaUrl)) {
            return false;
        }
        MediaUrl mediaUrl = (MediaUrl) obj;
        if (Util.areEqual(this.mediaId, mediaUrl.mediaId) && Util.areEqual(this.playbackProperties, mediaUrl.playbackProperties) && this.loopCount == mediaUrl.loopCount && this.clipStartPositionMs == mediaUrl.clipStartPositionMs && this.clipEndPositionMs == mediaUrl.clipEndPositionMs) {
            return true;
        }
        return false;
    }

    public long getClipEndPositionMs() {
        return this.clipEndPositionMs;
    }

    public long getClipStartPositionMs() {
        return this.clipStartPositionMs;
    }

    @Nullable
    public String getCustomCacheKey() {
        return this.playbackProperties.customCacheKey;
    }

    @Nullable
    public Map<String, String> getHeaders() {
        return this.playbackProperties.headers;
    }

    public int getLoopCount() {
        return this.loopCount;
    }

    public String getOverrideExtension() {
        return this.playbackProperties.overrideExtension;
    }

    @NonNull
    public Uri getUri() {
        return this.playbackProperties.uri;
    }

    public String getUserAgent() {
        return this.playbackProperties.userAgent;
    }

    public synchronized boolean hasNextBackupSource() {
        List<PlaybackProperties> list = this.backupUrlList;
        if (!(list == null || list.size() == 0)) {
            if (this.backupUrlListIndex < this.backupUrlList.size()) {
                if (this.backupUrlList.get(this.backupUrlListIndex) != null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = this.playbackProperties.hashCode();
        long j = this.clipStartPositionMs;
        long j2 = this.clipEndPositionMs;
        int hashCode2 = (((((((hashCode + (this.mediaId.hashCode() * 31)) * 31) + this.loopCount) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        CipherConfiguration cipherConfiguration = this.cipherConfiguration;
        if (cipherConfiguration != null) {
            i = cipherConfiguration.hashCode();
        } else {
            i = 0;
        }
        return hashCode2 + i;
    }

    public int inferContentType() {
        AssertUtil.checkNotNull(this.mediaId);
        AssertUtil.checkNotNull(this.playbackProperties.uri);
        PlaybackProperties playbackProperties = this.playbackProperties;
        int inferContentType = Util.inferContentType(playbackProperties.uri, playbackProperties.overrideExtension);
        if (inferContentType == 0) {
            return 0;
        }
        int i = 1;
        if (inferContentType != 1) {
            i = 2;
            if (inferContentType != 2) {
                i = 4;
                if (isFileDescriptor()) {
                    return 4;
                }
                if (isHttpLiveFlv()) {
                    return 10;
                }
                int inferContentType2 = inferContentType2(this.playbackProperties.uri);
                if (inferContentType2 != 3) {
                    return inferContentType2;
                }
                String scheme = this.playbackProperties.uri.getScheme();
                if (!TextUtils.isEmpty(scheme) && !"file".equals(scheme)) {
                    if (SCHEME_ASSET.equals(scheme)) {
                        return 6;
                    }
                    if ("content".equals(scheme)) {
                        return 5;
                    }
                    if ("data".equals(scheme)) {
                        return 8;
                    }
                    if ("rawresource".equals(scheme)) {
                        return 7;
                    }
                    if (SCHEME_RTMP.equals(scheme)) {
                        return 9;
                    }
                    return 3;
                }
            }
        }
        return i;
    }

    public boolean isFileDescriptor() {
        if (this.playbackProperties.fdProperties != null) {
            return true;
        }
        return false;
    }

    public boolean isHttpLiveFlv() {
        String str = ((PlaybackProperties) AssertUtil.checkNotNull(this.playbackProperties)).overrideExtension;
        if (str == null || (!str.equals(Constants.URL_OVERRIDE_EXTENSION_HTTP_FLV) && !str.equals(Constants.URL_OVERRIDE_EXTENSION_HTTP_LIVE_FLV))) {
            return false;
        }
        return true;
    }

    public boolean isHttpRequestHeadersEmpty() {
        Map<String, String> map = ((PlaybackProperties) AssertUtil.checkNotNull(this.playbackProperties)).headers;
        if (map == null || map.size() == 0) {
            return true;
        }
        return false;
    }

    public boolean isLocalFileUri() {
        int inferContentType = inferContentType();
        if (inferContentType == 4 || inferContentType == 5 || inferContentType == 6 || inferContentType == 7) {
            return true;
        }
        return false;
    }

    public synchronized PlaybackProperties nextBackupSource() {
        List<PlaybackProperties> list;
        int i;
        AssertUtil.checkState(hasNextBackupSource());
        list = this.backupUrlList;
        i = this.backupUrlListIndex;
        this.backupUrlListIndex = i + 1;
        return list.get(i);
    }

    @Override // java.lang.Object
    public String toString() {
        return this.mediaId.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mediaId);
        parcel.writeParcelable(this.playbackProperties, i);
        parcel.writeList(this.backupUrlList);
        parcel.writeInt(this.loopCount);
        parcel.writeLong(this.clipStartPositionMs);
        parcel.writeLong(this.clipEndPositionMs);
        parcel.writeParcelable(this.cipherConfiguration, i);
    }

    public static MediaUrl fromUri(Uri uri) {
        return new Builder(uri).build();
    }

    public MediaUrl(Parcel parcel) {
        this.mediaId = parcel.readString();
        this.playbackProperties = (PlaybackProperties) parcel.readParcelable(PlaybackProperties.class.getClassLoader());
        this.backupUrlList = parcel.readArrayList(PlaybackProperties.class.getClassLoader());
        this.loopCount = parcel.readInt();
        this.clipStartPositionMs = parcel.readLong();
        this.clipEndPositionMs = parcel.readLong();
        this.cipherConfiguration = (CipherConfiguration) parcel.readParcelable(CipherConfiguration.class.getClassLoader());
    }
}
