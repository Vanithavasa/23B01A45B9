import axios from "axios";

export const fetchNotifications = async () => {
  const response = await axios.get(
    "http://4.224.186.213/evaluation-service/notifications"
  );

  return response.data.notifications;
};