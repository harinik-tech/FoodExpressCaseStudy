
package dao;

import entity.Rider;
import java.util.List;

public interface IRiderService {

    Rider getRiderById(int riderId);

    List<Rider> getAllRiders();

    void addRider(Rider riderData);

    void updateRider(Rider riderData);

    void deleteRider(int riderId);
}
