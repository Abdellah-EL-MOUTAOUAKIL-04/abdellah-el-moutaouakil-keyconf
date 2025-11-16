import {Conference} from './Conference';

export interface Review {
  id:         number;
  date:       Date;
  text:       string;
  stars:      number;
  conference: Conference;
}
