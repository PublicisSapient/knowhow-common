package com.publicissapient.kpidashboard.common.model.slingshot;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SlingshotTaskSyncSchedule {
    private String cron;
    private Boolean enabled;
    /** IANA zone id as returned by Slingshot, e.g. "UTC". */
    private String timezone;
}
