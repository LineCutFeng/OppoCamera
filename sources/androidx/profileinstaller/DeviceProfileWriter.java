package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.profileinstaller.DeviceProfileWriter;
import androidx.profileinstaller.ProfileInstaller;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class DeviceProfileWriter {
    @NonNull
    private final String mApkName;
    @NonNull
    private final AssetManager mAssetManager;
    @NonNull
    private final File mCurProfile;
    @NonNull
    private final ProfileInstaller.DiagnosticsCallback mDiagnostics;
    @NonNull
    private final Executor mExecutor;
    @Nullable
    private DexProfileData[] mProfile;
    @NonNull
    private final String mProfileMetaSourceLocation;
    @NonNull
    private final String mProfileSourceLocation;
    @Nullable
    private byte[] mTranscodedProfile;
    private boolean mDeviceSupportsAotProfile = false;
    @Nullable
    private final byte[] mDesiredVersion = desiredVersion();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DeviceProfileWriter(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull ProfileInstaller.DiagnosticsCallback diagnosticsCallback, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull File file) {
        this.mAssetManager = assetManager;
        this.mExecutor = executor;
        this.mDiagnostics = diagnosticsCallback;
        this.mApkName = str;
        this.mProfileSourceLocation = str2;
        this.mProfileMetaSourceLocation = str3;
        this.mCurProfile = file;
    }

    @Nullable
    private DeviceProfileWriter addMetadata(DexProfileData[] dexProfileDataArr, byte[] bArr) {
        InputStream openStreamFromAssets;
        try {
            openStreamFromAssets = openStreamFromAssets(this.mAssetManager, this.mProfileMetaSourceLocation);
        } catch (FileNotFoundException e) {
            this.mDiagnostics.onResultReceived(9, e);
        } catch (IOException e2) {
            this.mDiagnostics.onResultReceived(7, e2);
        } catch (IllegalStateException e3) {
            this.mProfile = null;
            this.mDiagnostics.onResultReceived(8, e3);
        }
        if (openStreamFromAssets != null) {
            try {
                this.mProfile = ProfileTranscoder.readMeta(openStreamFromAssets, ProfileTranscoder.readHeader(openStreamFromAssets, ProfileTranscoder.MAGIC_PROFM), bArr, dexProfileDataArr);
                openStreamFromAssets.close();
                return this;
            } catch (Throwable th) {
                try {
                    openStreamFromAssets.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            if (openStreamFromAssets != null) {
                openStreamFromAssets.close();
            }
            return null;
        }
    }

    private void assertDeviceAllowsProfileInstallerAotWritesCalled() {
        if (!this.mDeviceSupportsAotProfile) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    @Nullable
    private static byte[] desiredVersion() {
        int i = Build.VERSION.SDK_INT;
        if (i <= 33 && i == 33) {
            return ProfileVersion.V015_S;
        }
        return null;
    }

    @Nullable
    private InputStream getProfileInputStream(AssetManager assetManager) {
        try {
            return openStreamFromAssets(assetManager, this.mProfileSourceLocation);
        } catch (FileNotFoundException e) {
            this.mDiagnostics.onResultReceived(6, e);
            return null;
        } catch (IOException e2) {
            this.mDiagnostics.onResultReceived(7, e2);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$result$0(int i, Object obj) {
        this.mDiagnostics.onResultReceived(i, obj);
    }

    @Nullable
    private InputStream openStreamFromAssets(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.mDiagnostics.onDiagnosticReceived(5, null);
            }
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x0000 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: androidx.profileinstaller.DeviceProfileWriter */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: androidx.profileinstaller.DeviceProfileWriter */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: androidx.profileinstaller.DeviceProfileWriter */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: androidx.profileinstaller.DeviceProfileWriter */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Nullable
    private DexProfileData[] readProfileInternal(InputStream inputStream) {
        int i;
        try {
            try {
                i = 7;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    this.mDiagnostics.onResultReceived(7, e);
                }
                throw th;
            }
        } catch (IOException e2) {
            ProfileInstaller.DiagnosticsCallback diagnosticsCallback = this.mDiagnostics;
            diagnosticsCallback.onResultReceived(i, e2);
            this = diagnosticsCallback;
        }
        try {
            DexProfileData[] readProfile = ProfileTranscoder.readProfile(inputStream, ProfileTranscoder.readHeader(inputStream, ProfileTranscoder.MAGIC_PROF), this.mApkName);
            try {
                inputStream.close();
                return readProfile;
            } catch (IOException e3) {
                this.mDiagnostics.onResultReceived(7, e3);
                return readProfile;
            }
        } catch (IOException e4) {
            this.mDiagnostics.onResultReceived(7, e4);
            inputStream.close();
            this = this;
            return null;
        } catch (IllegalStateException e5) {
            this.mDiagnostics.onResultReceived(8, e5);
            inputStream.close();
            this = this;
            return null;
        }
    }

    private static boolean requiresMetadata() {
        int i = Build.VERSION.SDK_INT;
        if (i <= 33 && i == 33) {
            return true;
        }
        return false;
    }

    private void result(int i, @Nullable Object obj) {
        this.mExecutor.execute(new Runnable(i, obj) { // from class: com.oplus.aiunit.vision.vh5
            public final /* synthetic */ int b;
            public final /* synthetic */ Object c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DeviceProfileWriter.a(DeviceProfileWriter.this, this.b, this.c);
            }
        });
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean deviceAllowsProfileInstallerAotWrites() {
        if (this.mDesiredVersion == null) {
            result(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        } else if (!this.mCurProfile.canWrite()) {
            result(4, null);
            return false;
        } else {
            this.mDeviceSupportsAotProfile = true;
            return true;
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DeviceProfileWriter read() {
        DeviceProfileWriter addMetadata;
        assertDeviceAllowsProfileInstallerAotWritesCalled();
        if (this.mDesiredVersion == null) {
            return this;
        }
        InputStream profileInputStream = getProfileInputStream(this.mAssetManager);
        if (profileInputStream != null) {
            this.mProfile = readProfileInternal(profileInputStream);
        }
        DexProfileData[] dexProfileDataArr = this.mProfile;
        if (dexProfileDataArr == null || !requiresMetadata() || (addMetadata = addMetadata(dexProfileDataArr, this.mDesiredVersion)) == null) {
            return this;
        }
        return addMetadata;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DeviceProfileWriter transcodeIfNeeded() {
        ByteArrayOutputStream byteArrayOutputStream;
        DexProfileData[] dexProfileDataArr = this.mProfile;
        byte[] bArr = this.mDesiredVersion;
        if (!(dexProfileDataArr == null || bArr == null)) {
            assertDeviceAllowsProfileInstallerAotWritesCalled();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                ProfileTranscoder.writeHeader(byteArrayOutputStream, bArr);
            } catch (IOException e) {
                this.mDiagnostics.onResultReceived(7, e);
            } catch (IllegalStateException e2) {
                this.mDiagnostics.onResultReceived(8, e2);
            }
            if (!ProfileTranscoder.transcodeAndWriteBody(byteArrayOutputStream, bArr, dexProfileDataArr)) {
                this.mDiagnostics.onResultReceived(5, null);
                this.mProfile = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.mTranscodedProfile = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.mProfile = null;
        }
        return this;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.profileinstaller.DexProfileData[], byte[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean write() {
        /*
            r5 = this;
            byte[] r0 = r5.mTranscodedProfile
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            r5.assertDeviceAllowsProfileInstallerAotWritesCalled()
            r2 = 0
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: FileNotFoundException -> 0x0044, IOException -> 0x003e, all -> 0x003c
            r3.<init>(r0)     // Catch: FileNotFoundException -> 0x0044, IOException -> 0x003e, all -> 0x003c
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: all -> 0x0032
            java.io.File r4 = r5.mCurProfile     // Catch: all -> 0x0032
            r0.<init>(r4)     // Catch: all -> 0x0032
            androidx.profileinstaller.Encoding.writeAll(r3, r0)     // Catch: all -> 0x0028
            r4 = 1
            r5.result(r4, r2)     // Catch: all -> 0x0028
            r0.close()     // Catch: all -> 0x0032
            r3.close()     // Catch: FileNotFoundException -> 0x0044, IOException -> 0x003e, all -> 0x003c
            r5.mTranscodedProfile = r2
            r5.mProfile = r2
            return r4
        L_0x0028:
            r4 = move-exception
            r0.close()     // Catch: all -> 0x002d
            goto L_0x0031
        L_0x002d:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch: all -> 0x0032
        L_0x0031:
            throw r4     // Catch: all -> 0x0032
        L_0x0032:
            r0 = move-exception
            r3.close()     // Catch: all -> 0x0037
            goto L_0x003b
        L_0x0037:
            r3 = move-exception
            r0.addSuppressed(r3)     // Catch: FileNotFoundException -> 0x0044, IOException -> 0x003e, all -> 0x003c
        L_0x003b:
            throw r0     // Catch: FileNotFoundException -> 0x0044, IOException -> 0x003e, all -> 0x003c
        L_0x003c:
            r0 = move-exception
            goto L_0x004e
        L_0x003e:
            r0 = move-exception
            r3 = 7
            r5.result(r3, r0)     // Catch: all -> 0x003c
            goto L_0x0049
        L_0x0044:
            r0 = move-exception
            r3 = 6
            r5.result(r3, r0)     // Catch: all -> 0x003c
        L_0x0049:
            r5.mTranscodedProfile = r2
            r5.mProfile = r2
            return r1
        L_0x004e:
            r5.mTranscodedProfile = r2
            r5.mProfile = r2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.write():boolean");
    }
}
