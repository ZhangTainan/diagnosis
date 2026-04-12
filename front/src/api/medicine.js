import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/medicine/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}

export function get(id, number) {
  return axios.get("/medicine/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/medicine/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/medicine/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/medicine/delete", {
    params: {
      id,
    },
  });
}