package dedeadend.killmyapps.util;

import java.util.List;

import dedeadend.killmyapps.App;
import dedeadend.killmyapps.R;
import dedeadend.killmyapps.data.Killer;
import dedeadend.killmyapps.model.AppInfo;

public class QuickActionsHelper {

    public static final int ACTION_KILL = 1;
    public static final int ACTION_SLEEP = 2;
    public static final int ACTION_COMBO = 3;

    public static String statusAllDead() {
        return App.context.getString(R.string.status_all_clean);
    }

    public static String statusFailed() {
        return App.context.getString(R.string.status_failed);
    }

    public static String statusSlept() {
        return App.context.getString(R.string.status_slept);
    }

    public static String statusKilling() {
        return App.context.getString(R.string.status_killing);
    }

    public static String statusSleeping() {
        return App.context.getString(R.string.status_sleeping);
    }

    public interface Callback {
        void onComplete(Result result);
    }

    public static class Result {
        public boolean success;
        public String status;

        public Result(boolean success, String status) {
            this.success = success;
            this.status = status;
        }
    }

    public static void runAsync(int action, Callback callback) {
        App.executorService.execute(() -> {
            Result result = null;
            try {
                result = execute(action);
            } catch (Exception e) {
                LogHelper.create(LogHelper.TAG_QUICK_ACTIONS, e.getMessage());
                result = new Result(false, statusFailed());
            }
            finally {
                if (callback != null) {
                    final Result finalResult = result != null ? result : new Result(false, statusFailed());
                    App.handler.post(() -> callback.onComplete(finalResult));
                }
            }
        });
    }

    private static Result execute(int action) {
        if (action != ACTION_KILL && action != ACTION_SLEEP && action != ACTION_COMBO)
            return new Result(false, statusFailed());
        if (action == ACTION_KILL || action == ACTION_COMBO) {
            List<AppInfo> apps = AppListHelper.getFilteredAppsList(App.context, true);
            if (!Killer.killListOfApps(apps))
                return new Result(false, statusFailed());
            if (action == ACTION_KILL)
                return new Result(true, getDeadMessage(apps.size()));
        }
        return Killer.sleep() ? new Result(true, statusSlept()) : new Result(false, statusFailed());
    }

    private static String getDeadMessage(int count) {
        if (count == 0)
            return statusAllDead();
        return App.context.getString(R.string.status_dead_count, count);
    }
}
