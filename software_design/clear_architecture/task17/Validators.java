package clear_architecture.task17;

import clear_architecture.task17.model.CleaningDevice;
import clear_architecture.task17.result.MoveCheckResult;
import clear_architecture.task17.result.MoveResponse;
import clear_architecture.task17.result.SetDeviceResponse;

public class Validators {

    public static MoveCheckResult checkPosition(double newX, double newY) {
        double constrainedX = Math.max(0, Math.min(100, newX));
        double constrainedY = Math.max(0, Math.min(100, newY));

        MoveResponse response = (newX == constrainedX && newY == constrainedY)
                ? MoveResponse.OK
                : MoveResponse.BARRIER;

        return new MoveCheckResult(constrainedX, constrainedY, response);
    }

    public static SetDeviceResponse checkSetDevice(CleaningDevice newDevice) {
        if (newDevice == CleaningDevice.WATER) {
            //WATER checking logic
            return SetDeviceResponse.NO_WATER;
        } else if (newDevice == CleaningDevice.SOAP) {
            //SOAP checking logic
            return SetDeviceResponse.NO_SOAP;
        }

        return SetDeviceResponse.OK;
    }
}
