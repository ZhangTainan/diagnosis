import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/doctor/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}

export function get(id, number) {
  return axios.get("/doctor/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/doctor/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/doctor/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/doctor/delete", {
    params: {
      id,
    },
  });
}

export function getByPhone(phone) {
  return axios.get("/doctor/getByPhone", {
    params: {
      phone
    }
  })
}