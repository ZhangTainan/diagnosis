import axios from "./axios-instance";

/* 
getAverageScores
getStudentGenderCount
*/
export function getAverageScores() {
  return axios.get("/analysis/average-scores");
}
export function getStudentGenderCount() {
  return axios.get("/analysis/student-gender-count");
}
