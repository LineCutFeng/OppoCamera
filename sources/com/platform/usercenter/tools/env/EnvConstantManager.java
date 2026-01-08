package com.platform.usercenter.tools.env;

/* loaded from: classes4.dex */
public class EnvConstantManager implements IEnvConstant {
    private IEnvConstant install;

    /* loaded from: classes4.dex */
    public static class SingletonHolder {
        private static EnvConstantManager INSTANCE = new EnvConstantManager();

        private SingletonHolder() {
        }
    }

    public static EnvConstantManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @Override // com.platform.usercenter.tools.env.IEnvConstant
    public boolean DEBUG() {
        if (existInstall()) {
            return false;
        }
        return this.install.DEBUG();
    }

    @Override // com.platform.usercenter.tools.env.IEnvConstant
    public int ENV() {
        if (existInstall()) {
            return 0;
        }
        return this.install.ENV();
    }

    public boolean existInstall() {
        if (this.install == null) {
            return true;
        }
        return false;
    }

    public void setInstall(IEnvConstant iEnvConstant) {
        this.install = iEnvConstant;
    }

    private EnvConstantManager() {
    }
}
