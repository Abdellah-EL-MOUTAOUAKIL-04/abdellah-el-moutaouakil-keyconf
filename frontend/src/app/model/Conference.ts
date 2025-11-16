import {Keynote} from './Keynote';
import {Review} from './Review';

export interface Conference {
  id:                  number;
  title:               string;
  type:                string;
  date:                Date;
  duration:            number;
  numberOfRegistrants: number;
  score:               number;
  keynotesIds:         number[];
  keynotes:            Keynote[];
  reviews?:            Review[];
}
