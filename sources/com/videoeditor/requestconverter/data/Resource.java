package com.videoeditor.requestconverter.data;

import com.videoeditor.requestconverter.utils.MediaUtils;

/* loaded from: classes4.dex */
public class Resource<Detail> {
    private static final String TAG = "Resource";
    private AccessType mAccessType = AccessType.MEDIA_STORE;
    private ResourceType mResourceType = ResourceType.UNKNOWN;
    private String mMediaStoreUri = null;
    private String mFileProviderUri = null;
    private String mUrl = null;
    private Detail mDetail = null;
    private String mTargetFilePath = null;

    /* renamed from: com.videoeditor.requestconverter.data.Resource$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$videoeditor$requestconverter$data$Resource$AccessType;

        static {
            int[] iArr = new int[AccessType.values().length];
            $SwitchMap$com$videoeditor$requestconverter$data$Resource$AccessType = iArr;
            try {
                iArr[AccessType.MEDIA_STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$videoeditor$requestconverter$data$Resource$AccessType[AccessType.FILE_PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$videoeditor$requestconverter$data$Resource$AccessType[AccessType.URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum AccessType {
        BUILT_IN,
        MEDIA_STORE,
        FILE_PROVIDER,
        URL
    }

    /* loaded from: classes4.dex */
    public enum ResourceType {
        TEMPLATE,
        VIDEO,
        IMAGE,
        AUDIO,
        LOCAL_AUDIO,
        FILTER,
        FX,
        CAPTION,
        WATERMARK,
        TRANSITION,
        UNKNOWN
    }

    public Resource(ResourceType resourceType, AccessType accessType, String str) {
        setResource(resourceType, accessType, str);
    }

    public AccessType getAccessType() {
        return this.mAccessType;
    }

    public Detail getDetail() {
        return this.mDetail;
    }

    public String getFileProviderUri() {
        return this.mFileProviderUri;
    }

    public String getMediaStoreUri() {
        return this.mMediaStoreUri;
    }

    public ResourceType getResourceType() {
        return this.mResourceType;
    }

    public String getTargetFilePath() {
        return this.mTargetFilePath;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean isValid() {
        AccessType accessType = this.mAccessType;
        if (accessType == null || this.mResourceType == null) {
            return false;
        }
        int i = AnonymousClass1.$SwitchMap$com$videoeditor$requestconverter$data$Resource$AccessType[accessType.ordinal()];
        if (i != 1) {
            if (i == 2 && !MediaUtils.isValidUri(this.mFileProviderUri)) {
                return false;
            }
        } else if (!MediaUtils.isValidUri(this.mMediaStoreUri)) {
            return false;
        }
        if (this.mResourceType != ResourceType.UNKNOWN) {
            return true;
        }
        return false;
    }

    public void setDetail(Detail detail) {
        this.mDetail = detail;
    }

    public void setResource(ResourceType resourceType, AccessType accessType, String str) {
        setResource(resourceType, accessType, str, null);
    }

    public void setTargetFilePath(String str) {
        this.mTargetFilePath = str;
    }

    public void setResource(ResourceType resourceType, AccessType accessType, String str, Detail detail) {
        if (resourceType != null && accessType != null) {
            this.mResourceType = resourceType;
            this.mAccessType = accessType;
            this.mDetail = detail;
            int i = AnonymousClass1.$SwitchMap$com$videoeditor$requestconverter$data$Resource$AccessType[accessType.ordinal()];
            if (i == 1) {
                this.mMediaStoreUri = str;
            } else if (i == 2) {
                this.mFileProviderUri = str;
            } else if (i == 3) {
                this.mUrl = str;
            }
            this.mTargetFilePath = str;
        }
    }

    public Resource(ResourceType resourceType, AccessType accessType, String str, Detail detail) {
        setResource(resourceType, accessType, str, detail);
    }
}
