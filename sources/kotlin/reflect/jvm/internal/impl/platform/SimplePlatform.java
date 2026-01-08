package kotlin.reflect.jvm.internal.impl.platform;

/* compiled from: TargetPlatform.kt */
/* loaded from: classes12.dex */
public abstract class SimplePlatform {
    private final String platformName;
    private final TargetPlatformVersion targetPlatformVersion;

    public String getTargetName() {
        return getTargetPlatformVersion().getDescription();
    }

    public TargetPlatformVersion getTargetPlatformVersion() {
        return this.targetPlatformVersion;
    }

    public String toString() {
        boolean z;
        String targetName = getTargetName();
        if (targetName.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return this.platformName;
        }
        return this.platformName + " (" + targetName + ')';
    }
}
