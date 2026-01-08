package com.heytap.cloudkit.libpay.upgrade.http.response;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudSpaceProductResponse extends SpaceProductBaseInfo {
    private IdentityDesc identityDesc;
    private Long showQuota;

    @Keep
    /* loaded from: classes6.dex */
    public static class IdentityDesc {
        private List<IdentityDescVO> descContent;
        private IdentityDescVO descSubTitle;
        private String title;

        public List<IdentityDescVO> getDescContent() {
            return this.descContent;
        }

        public IdentityDescVO getDescTitle() {
            return this.descSubTitle;
        }

        public String getTitle() {
            return this.title;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class IdentityDescVO {
        private String identity;
        private String price;
        private String recovery;
        private boolean selected;
        private String share;
        private String space;

        public String getIdentity() {
            return this.identity;
        }

        public String getPrice() {
            return this.price;
        }

        public String getRecovery() {
            return this.recovery;
        }

        public String getShare() {
            return this.share;
        }

        public String getSpace() {
            return this.space;
        }

        public boolean isSelected() {
            return this.selected;
        }

        public void setSelected(boolean z) {
            this.selected = z;
        }
    }

    public IdentityDesc getIdentityDesc() {
        return this.identityDesc;
    }

    public Long getShowQuota() {
        return this.showQuota;
    }
}
