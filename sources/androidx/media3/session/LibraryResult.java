package androidx.media3.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.core.app.BundleCompat;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.mmb;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class LibraryResult<V> implements Bundleable {
    public static final int RESULT_ERROR_BAD_VALUE;
    public static final int RESULT_ERROR_INVALID_STATE;
    public static final int RESULT_ERROR_IO;
    public static final int RESULT_ERROR_NOT_SUPPORTED;
    public static final int RESULT_ERROR_PERMISSION_DENIED;
    public static final int RESULT_ERROR_SESSION_AUTHENTICATION_EXPIRED;
    public static final int RESULT_ERROR_SESSION_CONCURRENT_STREAM_LIMIT;
    public static final int RESULT_ERROR_SESSION_DISCONNECTED;
    public static final int RESULT_ERROR_SESSION_NOT_AVAILABLE_IN_REGION;
    public static final int RESULT_ERROR_SESSION_PARENTAL_CONTROL_RESTRICTED;
    public static final int RESULT_ERROR_SESSION_PREMIUM_ACCOUNT_REQUIRED;
    public static final int RESULT_ERROR_SESSION_SETUP_REQUIRED;
    public static final int RESULT_ERROR_SESSION_SKIP_LIMIT_REACHED;
    public static final int RESULT_ERROR_UNKNOWN;
    public static final int RESULT_INFO_SKIPPED;
    public static final int RESULT_SUCCESS;
    private static final int VALUE_TYPE_ERROR;
    private static final int VALUE_TYPE_ITEM;
    private static final int VALUE_TYPE_ITEM_LIST;
    private static final int VALUE_TYPE_VOID;
    public final long completionTimeMs;
    @Nullable
    public final MediaLibraryService.LibraryParams params;
    public final int resultCode;
    @Nullable
    public final V value;
    private final int valueType;
    private static final String FIELD_RESULT_CODE = Util.intToStringMaxRadix(0);
    private static final String FIELD_COMPLETION_TIME_MS = Util.intToStringMaxRadix(1);
    private static final String FIELD_PARAMS = Util.intToStringMaxRadix(2);
    private static final String FIELD_VALUE = Util.intToStringMaxRadix(3);
    private static final String FIELD_VALUE_TYPE = Util.intToStringMaxRadix(4);
    @UnstableApi
    public static final Bundleable.Creator<LibraryResult<Void>> VOID_CREATOR = new e9();
    @UnstableApi
    public static final Bundleable.Creator<LibraryResult<MediaItem>> ITEM_CREATOR = new u1();
    @UnstableApi
    public static final Bundleable.Creator<LibraryResult<ImmutableList<MediaItem>>> ITEM_LIST_CREATOR = new v9(1);
    @UnstableApi
    public static final Bundleable.Creator<LibraryResult<?>> UNKNOWN_TYPE_CREATOR = new mmb(0);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Code {
    }

    private LibraryResult(int i, long j, @Nullable MediaLibraryService.LibraryParams libraryParams, @Nullable V v, int i2) {
        this.resultCode = i;
        this.completionTimeMs = j;
        this.params = libraryParams;
        this.value = v;
        this.valueType = i2;
    }

    private static LibraryResult<?> fromBundle(Bundle bundle, @Nullable Integer num) {
        MediaLibraryService.LibraryParams libraryParams;
        boolean z = false;
        int i = bundle.getInt(FIELD_RESULT_CODE, 0);
        long j = bundle.getLong(FIELD_COMPLETION_TIME_MS, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(FIELD_PARAMS);
        Object obj = null;
        if (bundle2 == null) {
            libraryParams = null;
        } else {
            libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle2);
        }
        int i2 = bundle.getInt(FIELD_VALUE_TYPE);
        if (i2 != 1) {
            if (i2 == 2) {
                if (num == null || num.intValue() == 2) {
                    z = true;
                }
                Assertions.checkState(z);
                Bundle bundle3 = bundle.getBundle(FIELD_VALUE);
                if (bundle3 != null) {
                    obj = MediaItem.CREATOR.fromBundle(bundle3);
                }
            } else if (i2 == 3) {
                if (num == null || num.intValue() == 3) {
                    z = true;
                }
                Assertions.checkState(z);
                IBinder binder = BundleCompat.getBinder(bundle, FIELD_VALUE);
                if (binder != null) {
                    obj = BundleableUtil.fromBundleList(MediaItem.CREATOR, BundleListRetriever.getList(binder));
                }
            } else if (i2 != 4) {
                throw new IllegalStateException();
            }
        }
        return new LibraryResult<>(i, j, libraryParams, obj, 3);
    }

    /* JADX DEBUG: Type inference failed for r1v1. Raw type applied. Possible types: androidx.media3.session.LibraryResult<?>, androidx.media3.session.LibraryResult<androidx.media3.common.MediaItem> */
    public static LibraryResult<MediaItem> fromItemBundle(Bundle bundle) {
        return fromBundle(bundle, 2);
    }

    /* JADX DEBUG: Type inference failed for r1v1. Raw type applied. Possible types: androidx.media3.session.LibraryResult<?>, androidx.media3.session.LibraryResult<com.google.common.collect.ImmutableList<androidx.media3.common.MediaItem>> */
    public static LibraryResult<ImmutableList<MediaItem>> fromItemListBundle(Bundle bundle) {
        return fromBundle(bundle, 3);
    }

    public static LibraryResult<?> fromUnknownBundle(Bundle bundle) {
        return fromBundle(bundle, null);
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: androidx.media3.session.LibraryResult<?>, androidx.media3.session.LibraryResult<java.lang.Void> */
    public static LibraryResult<Void> fromVoidBundle(Bundle bundle) {
        return fromUnknownBundle(bundle);
    }

    public static <V> LibraryResult<V> ofError(int i) {
        return ofError(i, null);
    }

    public static LibraryResult<MediaItem> ofItem(MediaItem mediaItem, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        verifyMediaItem(mediaItem);
        return new LibraryResult<>(0, SystemClock.elapsedRealtime(), libraryParams, mediaItem, 2);
    }

    public static LibraryResult<ImmutableList<MediaItem>> ofItemList(List<MediaItem> list, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        for (MediaItem mediaItem : list) {
            verifyMediaItem(mediaItem);
        }
        return new LibraryResult<>(0, SystemClock.elapsedRealtime(), libraryParams, ImmutableList.copyOf((Collection) list), 3);
    }

    public static LibraryResult<Void> ofVoid() {
        return new LibraryResult<>(0, SystemClock.elapsedRealtime(), null, null, 1);
    }

    private static void verifyMediaItem(MediaItem mediaItem) {
        boolean z;
        Assertions.checkNotEmpty(mediaItem.mediaId, "mediaId must not be empty");
        boolean z2 = true;
        if (mediaItem.mediaMetadata.isBrowsable != null) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "mediaMetadata must specify isBrowsable");
        if (mediaItem.mediaMetadata.isPlayable == null) {
            z2 = false;
        }
        Assertions.checkArgument(z2, "mediaMetadata must specify isPlayable");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (r2 != 4) goto L_0x0059;
     */
    @Override // androidx.media3.common.Bundleable
    @androidx.media3.common.util.UnstableApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Bundle toBundle() {
        /*
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = androidx.media3.session.LibraryResult.FIELD_RESULT_CODE
            int r2 = r4.resultCode
            r0.putInt(r1, r2)
            java.lang.String r1 = androidx.media3.session.LibraryResult.FIELD_COMPLETION_TIME_MS
            long r2 = r4.completionTimeMs
            r0.putLong(r1, r2)
            androidx.media3.session.MediaLibraryService$LibraryParams r1 = r4.params
            if (r1 == 0) goto L_0x0020
            java.lang.String r2 = androidx.media3.session.LibraryResult.FIELD_PARAMS
            android.os.Bundle r1 = r1.toBundle()
            r0.putBundle(r2, r1)
        L_0x0020:
            java.lang.String r1 = androidx.media3.session.LibraryResult.FIELD_VALUE_TYPE
            int r2 = r4.valueType
            r0.putInt(r1, r2)
            V r1 = r4.value
            if (r1 != 0) goto L_0x002c
            return r0
        L_0x002c:
            int r2 = r4.valueType
            r3 = 1
            if (r2 == r3) goto L_0x005a
            r3 = 2
            if (r2 == r3) goto L_0x004e
            r1 = 3
            if (r2 == r1) goto L_0x003b
            r4 = 4
            if (r2 == r4) goto L_0x005a
            goto L_0x0059
        L_0x003b:
            java.lang.String r1 = androidx.media3.session.LibraryResult.FIELD_VALUE
            androidx.media3.common.BundleListRetriever r2 = new androidx.media3.common.BundleListRetriever
            V r4 = r4.value
            com.google.common.collect.ImmutableList r4 = (com.google.common.collect.ImmutableList) r4
            com.google.common.collect.ImmutableList r4 = androidx.media3.common.util.BundleableUtil.toBundleList(r4)
            r2.<init>(r4)
            androidx.core.app.BundleCompat.putBinder(r0, r1, r2)
            goto L_0x0059
        L_0x004e:
            java.lang.String r4 = androidx.media3.session.LibraryResult.FIELD_VALUE
            androidx.media3.common.MediaItem r1 = (androidx.media3.common.MediaItem) r1
            android.os.Bundle r1 = r1.toBundle()
            r0.putBundle(r4, r1)
        L_0x0059:
            return r0
        L_0x005a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.LibraryResult.toBundle():android.os.Bundle");
    }

    public static <V> LibraryResult<V> ofError(int i, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        Assertions.checkArgument(i != 0);
        return new LibraryResult<>(i, SystemClock.elapsedRealtime(), libraryParams, null, 4);
    }

    public static LibraryResult<Void> ofVoid(@Nullable MediaLibraryService.LibraryParams libraryParams) {
        return new LibraryResult<>(0, SystemClock.elapsedRealtime(), libraryParams, null, 1);
    }
}
