package dedeadend.killmyapps.service;

import dedeadend.killmyapps.R;
import dedeadend.killmyapps.util.QuickActionsHelper;

public class SleepTileService extends BaseTileService {
    @Override
    protected int getAction() {
        return QuickActionsHelper.ACTION_SLEEP;
    }

    @Override
    protected String getIdleLabel() {
        return getString(R.string.shortcut_sleep_short);
    }

    @Override
    protected String getWorkingLabel() {
        return QuickActionsHelper.statusSleeping();
    }
}
